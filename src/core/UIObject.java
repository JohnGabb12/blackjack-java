package core;

import java.awt.Point;

public class UIObject {
    
    private Point position;
    private String content;
    private Point offset;

    public UIObject(Point position, String content) {
        this.position = position != null ? position : new Point(0,0);
        this.content = content != null ? content : "";
        this.offset = new Point(0,0);
    }

    public UIObject(Point position, String content, Point offset) {
        this.position = position != null ? position : new Point(0,0);
        this.content = content != null ? content : "";
        this.offset = offset != null ? offset : new Point(0,0);
    }

    public UIObject setPosition(Point position) {
        this.position = position;
        return this;
    }

    public UIObject setOffset(Point offset) {
        this.offset = offset;
        return this;
    }

    public UIObject setContent(String content) {
        this.content = content;
        return this;
    }

    public Point getPosition() {
        return this.position;
    }

    public Point getOffset() {
        return this.offset;
    }

    public String getContent() {
        return this.content;
    }
}