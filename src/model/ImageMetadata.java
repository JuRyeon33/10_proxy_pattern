package model;

public class ImageMetadata {
    private String filename;
    private long fileSize;
    private String format;
    private int width, height;
    private AccessLevel requiredLevel;
    private boolean isPrivate;

    public ImageMetadata(String filename, long fileSize, String format,
                         int width, int height, AccessLevel requiredLevel) {
        this.filename = filename;
        this.fileSize = fileSize;
        this.format = format;
        this.width = width;
        this.height = height;
        this.requiredLevel = requiredLevel;
        this.isPrivate = false;
    }

    public String getFilename() { return filename; }
    public long getFileSize() { return fileSize; }
    public String getFormat() { return format; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public AccessLevel getRequiredLevel() { return requiredLevel; }
    public boolean isPrivate() { return isPrivate; }
    public void setPrivate(boolean isPrivate) { this.isPrivate = isPrivate; }

    @Override
    public String toString() {
        return String.format("%s (%dx%d, %s, %s)",
                filename, width, height, format, requiredLevel);
    }
}