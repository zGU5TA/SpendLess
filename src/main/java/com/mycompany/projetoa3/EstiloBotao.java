package com.mycompany.projetoa3;

import java.awt.Color;
import javax.swing.JButton;

/**
 * Ajustes visuais compartilhados pelos botões do sistema.
 *
 * Por que isto existe: o programa usa o visual Nimbus, que pinta o botão DESATIVADO com um
 * fundo claro e ignora o setBackground() do código. Como os botões têm texto branco
 * (setForeground(Color.WHITE)), o texto ficava branco sobre cinza-claro e não dava para ler.
 * Aqui o texto passa a ficar cinza-escuro enquanto o botão está desativado e volta à cor
 * original quando ele é ativado de novo.
 */
public final class EstiloBotao {

    /** Cor do texto de um botão desativado: legível sobre o fundo claro que o Nimbus usa. */
    public static final Color TEXTO_DESATIVADO = new Color(90, 90, 90);

    private EstiloBotao() {
    }

    /**
     * Mantém o texto legível quando o botão é ativado/desativado.
     * Chame depois de definir a cor do texto (setForeground) do botão.
     */
    public static void garantirTextoLegivel(JButton botao) {
        final Color textoNormal = botao.getForeground();
        atualizarTexto(botao, textoNormal);
        botao.addPropertyChangeListener("enabled", e -> atualizarTexto(botao, textoNormal));
    }

    private static void atualizarTexto(JButton botao, Color textoNormal) {
        botao.setForeground(botao.isEnabled() ? textoNormal : TEXTO_DESATIVADO);
    }
}
