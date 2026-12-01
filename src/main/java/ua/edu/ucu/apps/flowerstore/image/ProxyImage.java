package ua.edu.ucu.apps.flowerstore.image;

import java.nio.file.Path;
import java.util.Objects;

/**
 * A virtual proxy for {@link RealImage}: creating the proxy loads nothing; the real image is loaded
 * on the first {@link #display()} and reused afterwards.
 */
public class ProxyImage implements MyImage {
    private final Path path;
    private RealImage realImage;

    public ProxyImage(Path path) {
        this.path = Objects.requireNonNull(path, "path");
    }

    @Override
    public synchronized String display() {
        if (realImage == null) {
            realImage = new RealImage(path);
        }
        return realImage.display();
    }
}
