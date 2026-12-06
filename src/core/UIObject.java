package core;

import java.awt.Point;
import java.awt.geom.Point2D;

public class UIObject {

    private Point position;
    private String content;
    private Point offset;
    private Point2D.Float anchor;
    private boolean opaque;

    public UIObject(Point position, String content) {
        this(position, content, new Point(0, 0), new Point2D.Float(0.0f, 0.0f), true);
    }

    public UIObject(Point position, String content, Point offset) {
        this(position, content, offset, new Point2D.Float(0.0f, 0.0f), true);
    }

    public UIObject(Point position, String content, Point offset, Point2D.Float anchor) {
        this(position, content, offset, anchor, true);
    }

    public UIObject(Point position, String content, Point offset, Point2D.Float anchor, boolean opaque) {
        this.position = position != null ? position : new Point(0, 0);
        this.content = content != null ? content : "";
        this.offset = offset != null ? offset : new Point(0, 0);
        this.anchor = anchor != null ? anchor : new Point2D.Float(0.0f, 0.0f);
        this.opaque = opaque;
    }

    public static UIObject create(int pos_x, int pos_y, String content) {
        UIObject new_UIObject =  new UIObject(
            new Point(pos_x, pos_y),
            content,
            new Point(),
            new Point2D.Float(),
            false
        );
        return new_UIObject;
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

    public UIObject setAnchor(Point2D.Float anchor) {
        this.anchor = anchor;
        return this;
    }

    public UIObject setOpaque(boolean opaque) {
        this.opaque = opaque;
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

    public Point2D.Float getAnchor() {
        return this.anchor;
    }

    public boolean isOpaque() {
        return this.opaque;
    }
}
