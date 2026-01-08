package my_base;

import base.KeyboardListener;
import my_game.MyCharacter;

public class MyKeyboardListener extends KeyboardListener {

    private MyContent myContent;

    public MyKeyboardListener(MyContent content) {
        super();
        this.myContent = content;
        this.content = content; 
    }

    @Override
    public void directionalKeyPressed(Direction direction) {
        if (myContent == null || myContent.getPlayer1() == null) return;
        MyCharacter p1 = myContent.getPlayer1();

        if (direction == Direction.RIGHT) p1.moveLocation(30, 0);
        else if (direction == Direction.LEFT) p1.moveLocation(-30, 0);
        else if (direction == Direction.UP) p1.jump();
    }

    @Override
    public void characterTyped(char c) {
        if (myContent == null || myContent.getPlayer2() == null) return;
        MyCharacter p2 = myContent.getPlayer2();
        
        char lower = Character.toLowerCase(c);
        if (lower == 'd') p2.moveLocation(30, 0);
        else if (lower == 'a') p2.moveLocation(-30, 0);
        else if (lower == 'w') p2.jump();
    }
}