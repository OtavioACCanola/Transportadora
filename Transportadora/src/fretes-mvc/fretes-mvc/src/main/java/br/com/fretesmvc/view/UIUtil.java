package br.com.fretesmvc.view;

import java.text.NumberFormat;
import java.util.Locale;

public class UIUtil {

    public static final NumberFormat BRL = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
}
