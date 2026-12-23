package thepawsshop;

public class ThePawsShop {

    
    public static void main(String[] args) {
        
        ProgressBar pb = new ProgressBar();
        pb.setVisible(true);
        try{
            for (int x=0;x<=100;x++) 
            {
                Thread.sleep(60);
                pb.lblloading.setText(Integer.toString(x)+"%");
                pb.jProgressBar2.setValue(x);
            }
                Login lf = new Login();
                lf.setVisible(true);
                pb.setVisible(false);
                
            } catch (Exception ex)
                
            {
            }
    }
}