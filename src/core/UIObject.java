package core;

import java.awt.Point;

public class UIObject {
    
    private Point position;
    private String content;

    public UIObject(Point position, String content) {
        this.position = position != null ? position : new Point(0,0);
        this.content = content != null ? content : "";
    }

    public void setPosition(Point position) {
        this.position = position;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Point getPosition() {
        return this.position;
    }

    public String getContent() {
        return this.content;
    }
}