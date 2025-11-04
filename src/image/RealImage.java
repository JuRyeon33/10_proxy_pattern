package image;

import model.ImageMetadata;

public class RealImage implements Image {
    private ImageMetadata metadata;
    private byte[] imageData;
    private boolean loaded;

    public RealImage(ImageMetadata metadata) {
        this.metadata = metadata;
        this.loaded = false;
    }

    private void loadImageIfNeeded() {
        if(!loaded) {
            loadImage();
        }
    }

    private void loadImage() {
        System.out.println("🔄 이미지 로딩 중: " + metadata.getFilename());

        long loadTime = metadata.getFileSize() / (1024 * 1024);
        try {
            Thread.sleep(Math.max(500, loadTime * 1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        imageData = new byte[(int) metadata.getFileSize()];
        for (int i = 0; i < imageData.length; i++) {
            imageData[i] = (byte) (i % 256);
        }

        loaded = true;
        System.out.println("✅ 이미지 로딩 완료: " + metadata.getFilename() +
                " (" + (metadata.getFileSize() / 1024) + "KB)");
    }

    @Override
    public void display() {
        loadImageIfNeeded();
        System.out.println("🖼️  이미지 표시: " + metadata.getFilename() +
                " (" + metadata.getWidth() + "x" + metadata.getHeight() + ")");
    }

    @Override
    public void displayThumbnail() {
        System.out.println("🖼️  썸네일 표시: " + metadata.getFilename() +
                " (썸네일 모드)");
    }

    @Override
    public ImageMetadata getMetadata() {
        return metadata;
    }

    @Override
    public byte[] getImageData() {
        loadImageIfNeeded();
        return imageData.clone();
    }

    @Override
    public boolean isLoaded() {
        return loaded;
    }
}