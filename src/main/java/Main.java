import zero.ui.Label;
import zero.App;

public class Main extends App {
    int score = 0;
    int seed = 7;
    boolean over = false;
    public void setup() {
        var label = new Label("Raeach to 5 points !");
        var button = new zero.ui.Button("Try your luck");
        button.onClick(() -> {
            seed = (seed*5+1)%16;
            if(over){score=0; over = false;}
            else if (seed<3) over = true;
            else {
                score++;
                over = score == 5;
            }
            label.setText(over ?(score == 5? "You win!" : "Game over! Score: " + score): "Score: " + score);
            button.setText(over? "Play again" : "Try your luck");

        });
        show(new zero.ui.Column(label, button));
    }
    public static void main(String[] args) { launch(args); }
}
