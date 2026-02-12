package pong;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.Random;

public class Ball {

    public double x, y;
    public int width, height;

    public double dx, dy;
    private double speed      = 1.2;   
    private final double MIN_SPEED = 1.2;   
    private final double MAX_SPEED = 4.0;   
    private final double ACCEL     = 0.02; 

    private static final Random RNG = new Random();
    private static int randAngle(int min, int max) {
        return min + RNG.nextInt(max - min + 1);
    }

    public Ball(int x, int y){
        this.x = x;
        this.y = y;
        this.width = 3;
        this.height = 3;

        int angle = randAngle(46, 120);
        dx = Math.cos(Math.toRadians(angle));
        dy = Math.sin(Math.toRadians(angle));
        if (RNG.nextBoolean()) dy = -dy;

        speed = MIN_SPEED;
    }

    private void reset(boolean towardPlayer) {
        x = Game.WIDTH  / 2.0 - width  / 2.0;
        y = Game.HEIGHT / 2.0 - height / 2.0;

        int angle = randAngle(46, 120);
        double ndx = Math.cos(Math.toRadians(angle));
        double ndy = Math.sin(Math.toRadians(angle));

        dy = towardPlayer ? Math.abs(ndy) : -Math.abs(ndy);
        dx = ndx;

        speed = MIN_SPEED; 
    }

    public void tick(){
        boolean collided = false; 

      
        if (x + dx * speed <= 0 || x + dx * speed + width >= Game.WIDTH) {
            dx *= -1;
            collided = true;       
            speed = Math.max(MIN_SPEED, speed * 0.9); 
        }

       
        if (y + height >= Game.HEIGHT) {
            Game.enemyScore++;
            reset(true);     
            return;
        } else if (y <= 0) {
            Game.playerScore++;
            reset(false);    
            return;
        }


        Rectangle nextBounds = new Rectangle(
            (int) Math.round(x + dx * speed),
            (int) Math.round(y + dy * speed),
            width, height
        );

        Rectangle boundsPlayer = new Rectangle(
            Game.player.x, Game.player.y, Game.player.width, Game.player.height
        );

        Rectangle boundsEnemy = new Rectangle(
            (int) Game.enemy.x, (int) Game.enemy.y, Game.enemy.width, Game.enemy.height
        );

        if (nextBounds.intersects(boundsPlayer)) {
            int angle = randAngle(46, 120);
            dx = Math.cos(Math.toRadians(angle));
            dy = -Math.abs(Math.sin(Math.toRadians(angle))); 
            y = Game.player.y - height - 1;                  
            collided = true;
            speed = Math.max(MIN_SPEED, speed * 0.95);       
        } else if (nextBounds.intersects(boundsEnemy)) {
            int angle = randAngle(46, 120);
            dx = Math.cos(Math.toRadians(angle));
            dy =  Math.abs(Math.sin(Math.toRadians(angle))); 
            y = Game.enemy.y + Game.enemy.height + 1;
            collided = true;
            speed = Math.max(MIN_SPEED, speed * 0.95);
        }

        if (!collided) {
            speed = Math.min(MAX_SPEED, speed + ACCEL);
        }

        x += dx * speed;
        y += dy * speed;
    }

    public void render(Graphics g){
        g.setColor(Color.YELLOW);
        g.fillRect((int)x,(int) y, width, height);
    }




    
}
