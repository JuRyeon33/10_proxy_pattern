package image;

import model.ImageMetadata;

public class ImageProxy implements Image {
    private ImageMetadata metadata;
    private RealImage realImage;

    public ImageProxy(ImageMetadata metadata) {
        this.metadata = metadata;
    }

    private RealImage getRealImage() {
        if (realImage == null) {
            realImage = new RealImage(metadata);
        }
        return realImage;
    }

    @Override
    public void display() {
        System.out.println("📡 프록시를 통한 이미지 표시 요청");
        getRealImage().display();
    }

    @Override
    public void displayThumbnail() {
        System.out.println("📡 프록시를 통한 썸네일 표시 (로딩 없음)");
        System.out.println("🖼️  썸네일: " + metadata.getFilename());
    }

    @Override
    public ImageMetadata getMetadata() {
        return metadata;
    }

    @Override
    public byte[] getImageData() {
        System.out.println("📡 프록시를 통한 이미지 데이터 요청");
        return getRealImage().getImageData();
    }

    @Override
    public boolean isLoaded() {
        return realImage != null && realImage.isLoaded();
    }
}