package my_game;

import base.Game;
import base.GameCanvas;
import base.ShapeListener;
import shapes.Image;
import ui_elements.ScreenPoint;

public class MyCharacter implements ShapeListener {
    private String imageID; // מזהה ייחודי לכל שחקן
    private double posX, posY;
    private double velocityY = 0;
    private double gravity = 3.5;
    private double jumpStrength = -40.0;
    private boolean isGrounded = true; 
    private double floorY;

    // בנאי שמקבל ID
    public MyCharacter(String id) {
        this.imageID = id;
        this.posX = 400; // מיקום התחלתי X
        this.posY = 500; // מיקום התחלתי Y (יעודכן ב-addCharacter)
    }

    public void addToCanvas() {
        GameCanvas canvas = Game.UI().canvas();
        if (canvas == null) return;
        // משתמשים ב-imageID הייחודי
        Image image = new Image(imageID, "resources/Slime1.jpg", 200, 200, (int)posX, (int)posY);
        image.setShapeListener(this);
        image.setzOrder(100);
		image.setDraggable(true); // <--- הוסף את השורה הזו!
        canvas.addShape(image);
		Game.UI().canvas().requestFocusInWindow();
    }

    public void setLocation(ScreenPoint location) {
        this.posX = location.x;
        this.posY = location.y;
        this.floorY = location.y; 
        Game.UI().canvas().moveShapeToLocation(imageID, (int)Math.round(posX), (int)Math.round(posY));
    }

    public void jump() {
        if (isGrounded) {
            this.velocityY = jumpStrength;
            this.isGrounded = false;
        }
    }

    public void updatePhysics() {
        if (!isGrounded) {
            velocityY += gravity;
            posY += velocityY;
            if (posY >= floorY) {
                posY = floorY;
                velocityY = 0;
                isGrounded = true;
            }
            Game.UI().canvas().moveShapeToLocation(imageID, (int)Math.round(posX), (int)Math.round(posY));
        }
    }

    public void moveLocation(int dx, int dy) {
        this.posX += dx;
        Game.UI().canvas().moveShapeToLocation(imageID, (int)Math.round(posX), (int)Math.round(posY));
    }

    public ScreenPoint getLocation() { 
        return new ScreenPoint((int)Math.round(posX), (int)Math.round(posY)); 
    }
    public int getImageWidth() { return 200; }
    public int getImageHeight() { return 200; }

    @Override public void shapeMoved(String shapeID, int dx, int dy) { moveLocation(dx, 0); }
    @Override public void shapeStartDrag(String shapeID) {}
    @Override public void shapeEndDrag(String shapeID) {}
    @Override public void shapeClicked(String shapeID, int x, int y) {}
    @Override public void shapeRightClicked(String shapeID, int x, int y) {}
    @Override public void mouseEnterShape(String shapeID, int x, int y) {}
    @Override public void mouseExitShape(String shapeID, int x, int y) {}
}