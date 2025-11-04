package image;

import model.ImageMetadata;

public interface Image {
    void display();
    void displayThumbnail();
    ImageMetadata getMetadata();
    byte[] getImageData();
    boolean isLoaded();
}