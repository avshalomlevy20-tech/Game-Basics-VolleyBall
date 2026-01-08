package my_game;

import base.Game;
import base.GameCanvas;
import shapes.Image;
import ui_elements.ScreenPoint;

public class MyBall {
    private String imageID = "MyBall";
    private int width = 100;
    private int height = 100;
    private String imageName = "resources/ball.jpg";
    
    private double posX = 400, posY = 100;
    private double velocityX = 50.0, velocityY = 0.0;   
    private double gravity = 4.5;    
    private double friction = 0.92;  
    private double hitPower = 65.0; 

    public void addToCanvas() {
        GameCanvas canvas = Game.UI().canvas();
        if (canvas == null) return;
        Image image = new Image(imageID, imageName, width, height, (int)posX, (int)posY);
        image.setzOrder(100);
        canvas.addShape(image);
    }

    public void updatePhysics() {
        GameCanvas canvas = Game.UI().canvas();
        if (canvas == null) return;

        velocityY += gravity;
        posX += velocityX;
        posY += velocityY;

        // רצפה/תקרה
        if (posY + height >= canvas.getHeight()) {
            posY = canvas.getHeight() - height;
            velocityY = -velocityY * friction;
        } else if (posY <= 0) {
            posY = 0;
            velocityY = -velocityY;
        }

        // קירות
        if (posX + width >= canvas.getWidth()) {
            posX = canvas.getWidth() - width;
            velocityX = -velocityX;
        } else if (posX <= 0) {
            posX = 0;
            velocityX = -velocityX;
        }

        Game.UI().canvas().moveShapeToLocation(imageID, (int)Math.round(posX), (int)Math.round(posY));
    }

    public void checkAndHandleCollision(MyCharacter player) {
        int px = player.getLocation().x, py = player.getLocation().y;
        int pw = player.getImageWidth(), ph = player.getImageHeight();

        if (posX < px + pw && posX + width > px && posY < py + ph && posY + height > py) {
            double relativeHit = ((posX + width/2.0) - (px + pw/2.0)) / (pw/2.0);
            this.velocityX = relativeHit * hitPower;
            this.velocityY = -hitPower; 
            this.posY = py - height - 5;
        }
    }

    public ScreenPoint getLocation() { 
        return new ScreenPoint((int)Math.round(posX), (int)Math.round(posY)); 
    }
}