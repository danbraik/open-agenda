import java.util.Calendar;
import java.util.Locale;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SwingUtilities;
import controleur.TimeMachineController;
import vue.TimeMachinePane;

public class WeekYearTest implements Runnable {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.FRANCE);
        SwingUtilities.invokeAndWait(new WeekYearTest());
    }

    public void run() {
        TimeMachineController controller = new TimeMachineController();
        controller.setView(2014, 1);
        JPanel content = (JPanel) new TimeMachinePane(controller).getComponent(0);
        JSpinner year = (JSpinner) ((JPanel) content.getComponent(0)).getComponent(1);
        JSpinner week = (JSpinner) ((JPanel) content.getComponent(1)).getComponent(1);
        if (!year.getValue().equals(2014) || !week.getValue().equals(1))
            throw new AssertionError("2013-12-30 belongs to week 1 of 2014");

        year.setValue(2015);
        week.setValue(52);
        if (!Integer.valueOf(53).equals(week.getNextValue()))
            throw new AssertionError("Week 53 of 2015 should be available");
        week.setValue(53);
        year.setValue(2016);
        Calendar cal = controller.getCal();
        if (!week.getValue().equals(52) || cal.getWeekYear() != 2016 ||
                cal.get(Calendar.WEEK_OF_YEAR) != 52)
            throw new AssertionError("Week 53 should be clamped when changing to 2016");
    }
}
