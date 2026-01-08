package my_ui_elements;

import base.Game;
import my_base.MyContent;
import ui_elements.GameButton;

public class AddButton extends GameButton {
    
    public AddButton(String id, String name, int posX, int posY) {
        super(id, name, 100, 40, posX, posY);
    }

    @Override
public void action() {
    super.action();
    MyContent content = (MyContent) Game.Content();
    content.addCharacter();

    // טריק ה-Thread: מחכים רגע שהכפתור ישחרר את הלחיצה, ואז גונבים פוקוס
    new Thread(() -> {
        try {
            Thread.sleep(100); // מחכים עשירית שנייה
            if (Game.UI().canvas() != null) {
                Game.UI().canvas().setFocusable(true);
                Game.UI().canvas().requestFocusInWindow();
                // הדפסה ל-Console כדי שנדע שזה קרה
                System.out.println("Focus forcibly moved to Canvas");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }).start();
}
