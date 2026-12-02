package com.mycompany.projetoa3;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

/** Estilo compartilhado: fonte única, moeda em pt-BR, cabeçalho de tabela e nome curto. */
public final class EstiloVisual {

    private static final String FAMILIA = escolherFamilia();

    private EstiloVisual() {
    }

    private static String escolherFamilia() {
        try {
            String[] instaladas = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
            for (String preferida : new String[]{"Segoe UI", "Helvetica Neue", "Noto Sans", "DejaVu Sans"}) {
                if (Arrays.asList(instaladas).contains(preferida)) {
                    return preferida;
                }
            }
        } catch (Throwable ignorado) {
        }
        return Font.SANS_SERIF;
    }

    /** Única fonte do sistema. */
    public static Font fonte(int estilo, int tamanho) {
        return new Font(FAMILIA, estilo, tamanho);
    }

    /** Faz os componentes sem fonte explícita (diálogos, tabelas, campos) usarem a mesma família. */
    public static void aplicarFontePadrao() {
        Font base = fonte(Font.PLAIN, 13);
        UIManager.put("defaultFont", base);
        for (Object chave : UIManager.getDefaults().keySet().toArray()) {
            if (chave instanceof String && ((String) chave).endsWith(".font")) {
                UIManager.put(chave, base);
            }
        }
    }

    /** Ex.: 1234.5 -> "R$ 1.234,50". */
    public static String moeda(double valor) {
        return NumberFormat.getCurrencyInstance(new Locale("pt", "BR")).format(valor).replace(' ', ' ');
    }

    /** "Gustavo Moraes Saldanha" -> "Gustavo". */
    public static String primeiroNome(String nomeCompleto) {
        if (nomeCompleto == null || nomeCompleto.trim().isEmpty()) {
            return "Usuário";
        }
        return nomeCompleto.trim().split("\\s+")[0];
    }

    /** Cabeçalho colorido com texto branco (o Nimbus ignora setBackground do cabeçalho). */
    public static void estilizarCabecalho(JTable tabela, Color fundo) {
        JTableHeader h = tabela.getTableHeader();
        h.setReorderingAllowed(false);
        DefaultTableCellRenderer r = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean s, boolean f, int row, int col) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(t, v, false, false, row, col);
                l.setOpaque(true);
                l.setBackground(fundo);
                l.setForeground(Color.WHITE);
                l.setFont(fonte(Font.BOLD, 14));
                l.setHorizontalAlignment(JLabel.LEFT);
                l.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));
                return l;
            }
        };
        h.setDefaultRenderer(r);
    }
}
