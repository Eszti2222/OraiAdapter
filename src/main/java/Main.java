import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    public static void main(String[] args) {
        public Ablak(){
        SwingUtilities.invokeLater(new Runnable(()->{
            new Ablak().setVisible(true);
        });
    }
    }

//        JFrame f = new JFrame("Ablak");
//        f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        f.setBounds(0,0,320,240);
//        f.setVisible(true);
//
//        f.setLayout(new FlowLayout());
//
//        JButton b = new JButton("bezár");
//
//        f.add(b);
//
////        b.addActionListener(e -> {
////            System.exit(0);
////        });
//
//        b.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                f.dispose(); //ha nincs EXIT_ON_CLOSE
//                System.exit(0);
//            }
//        });


    }
}
