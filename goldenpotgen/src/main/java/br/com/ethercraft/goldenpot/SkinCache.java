package br.com.ethercraft.goldenpot;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.UUID;
import javax.imageio.ImageIO;

/** Isolated source-skin cache. Call off the server thread; no pack publication. */
public final class SkinCache {
    public record Result(Path path, String pixelHash, boolean changed) {}
    private final Path root;
    public SkinCache(Path root) { this.root = root.toAbsolutePath().normalize(); }

    public synchronized Result store(UUID player, BufferedImage skin) throws IOException {
        validate(skin);
        Files.createDirectories(root);
        Path target = root.resolve(player.toString() + ".png");
        if (Files.isSymbolicLink(target)) throw new IOException("Refusing symbolic link");
        String hash = hash(skin);
        if (Files.isRegularFile(target)) {
            BufferedImage old = ImageIO.read(target.toFile());
            if (old != null && hash.equals(hash(old))) return new Result(target, hash, false);
        }
        Path temp = Files.createTempFile(root, "skin-", ".tmp");
        try {
            if (!ImageIO.write(skin, "PNG", temp.toFile())) throw new IOException("PNG encoder unavailable");
            Files.move(temp, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } finally { Files.deleteIfExists(temp); }
        return new Result(target, hash, true);
    }

    private static void validate(BufferedImage image) throws IOException {
        if (image == null) throw new IOException("Missing skin");
        int w = image.getWidth(), h = image.getHeight();
        if (!((w == 64 && (h == 32 || h == 64)) || (w == 128 && h == 128)))
            throw new IOException("Unsupported skin dimensions: " + w + "x" + h);
    }

    public static String hash(BufferedImage image) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            ByteBuffer buffer = ByteBuffer.allocate(8);
            buffer.putInt(image.getWidth()).putInt(image.getHeight());
            digest.update(buffer.array());
            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {
                    buffer.clear();
                    buffer.putInt(image.getRGB(x, y));
                    digest.update(buffer.array(), 0, 4);
                }
            }
            return HexFormat.of().formatHex(digest.digest());
        } catch (NoSuchAlgorithmException impossible) { throw new IllegalStateException(impossible); }
    }
}
