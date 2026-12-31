package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.util.Format;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

/** Meratakan kanan dan memformat nilai Long sebagai mata uang Rupiah di JTable. */
public class RupiahRenderer extends DefaultTableCellRenderer {

    public RupiahRenderer() {
        setHorizontalAlignment(SwingConstants.RIGHT);
    }

    @Override
    protected void setValue(Object value) {
        if (value instanceof Number angka) {
            setText(Format.rupiah(angka.longValue()));
        } else {
            super.setValue(value);
        }
    }
}
