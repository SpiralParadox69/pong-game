package pong;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.awt.Font;
import java.awt.FontMetrics;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

    

public class Game extends Canvas implements Runnable, KeyListener {

    public static int WIDTH = 240;
    public static int HEIGHT = 120;
    public static int SCALE = 3;

    public BufferedImage layer = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);


    public static Player player;
    public static Enemy enemy;
    public static Ball ball;

    public static int playerScore = 0;
    public static int enemyScore  = 0;



    public Game(){
        this.setPreferredSize(new Dimension(WIDTH*SCALE, HEIGHT*SCALE));
        this.addKeyListener(this);
        player = new Player(100,HEIGHT-10);
        enemy = new Enemy(100, 0);
        ball = new Ball(100, HEIGHT/2 - 1);
    }


    public static void main(String[] args) {

        Game game = new Game();

        JFrame frame = new JFrame("Pong");
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        ImageIcon icon = new ImageIcon("res/Pong.png");
        frame.setIconImage(icon.getImage());
        frame.setVisible(true);

        new Thread(game).start();

    }

    public void tick(){
        player.tick();
        enemy.tick();
        ball.tick();

    }


    public void render(){
        BufferStrategy bs = this.getBufferStrategy();
        if(bs == null){
            this.createBufferStrategy(3);
            return;
        }
        Graphics g = layer.getGraphics();
        g.setColor(Color.BLACK);
        g.fillRect(0,0, WIDTH, HEIGHT);

        player.render(g);
        enemy.render(g);
        ball.render(g);
           g.setColor(Color.WHITE);
        g.setFont(new Font("Consolas", Font.BOLD, 14));
        String score = enemyScore + " : " + playerScore; 
        FontMetrics fm = g.getFontMetrics();
        int x = (WIDTH - fm.stringWidth(score)) / 2;
        int y = fm.getAscent() + 2; 
        g.drawString(score, x, y);
        
        g.dispose();

           Graphics g2 = bs.getDrawGraphics();
        g2.drawImage(layer, 0, 0, WIDTH * SCALE, HEIGHT * SCALE, null);
        g2.dispose();
        bs.show();
    }





    public void run() {

        while(true){
            tick();
            render();
            
            try {
                Thread.sleep(1000/60);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        
    }


    @Override
    public void keyTyped(KeyEvent e) {

    }


    @Override
    public void keyPressed(KeyEvent e) {
                if(e.getKeyCode() == KeyEvent.VK_RIGHT){
            player.right = true;
        }
        else if(e.getKeyCode() == KeyEvent.VK_LEFT){
            player.left = true;
        }
    }


    @Override
    public void keyReleased(KeyEvent e) {
                if(e.getKeyCode() == KeyEvent.VK_RIGHT){
            player.right = false;
        }
        else if(e.getKeyCode() == KeyEvent.VK_LEFT){
            player.left = false;
        }
    }

}
