import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CurrencyGUI extends JFrame {
    private JPanel JMain;
    private JTextField JtextFieldAmount;
    private JComboBox<String> comboBoxFrom;
    private JComboBox<String> comboBoxTo;
    private JButton btConvert;
    private JLabel JlabelEnterAmount;
    private JLabel JtextExchangeRate;
    private JLabel JLabelResult;
    private JLabel JtextFieldTo;
    private JLabel JtextCurrency;
    private JLabel JtextFieldFrom;

    private CurrencyConverter currencyConverter;
public CurrencyGUI() {
    setTitle("Currency Converter");
    setContentPane(JMain);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    pack();
    setVisible(true);


    currencyConverter = new CurrencyConverter("src/Currencies");


    for (Currency currency : currencyConverter.getCurrencyList()) {
        comboBoxFrom.addItem(currency.getShortName());
        comboBoxTo.addItem(currency.getShortName());
    }


    btConvert.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {

            convertCurrency();
        }
    });
}

    private void convertCurrency() {
        String fromCurrency = (String) comboBoxTo.getSelectedItem();
        String toCurrency = (String) comboBoxFrom.getSelectedItem();

        if (fromCurrency == null || toCurrency == null) {
            JOptionPane.showMessageDialog(JMain, "Please select both 'From' and 'To' currencies.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(JtextFieldAmount.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(JMain, "Please enter a valid numeric amount.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }



        double result = currencyConverter.convert(fromCurrency, toCurrency, amount);
        double exchangeRate = currencyConverter.getExchangeRate(fromCurrency, toCurrency);

        JtextExchangeRate.setText(String.format("Exchange Rate: %.6f", exchangeRate));
        JLabelResult.setText(String.format("Converted Amount: %.6f", result));
    }

    public static void main(String[] args) {

        new CurrencyGUI();
    }

}