/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.smartev;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public final class Theme {

    // Mencegah class dibuat menjadi object
    private Theme() {
    }

    // ==============================
    // WARNA UTAMA
    // ==============================

    public static final Color BACKGROUND =
            new Color(11, 18, 32);

    public static final Color SIDEBAR =
            new Color(13, 25, 44);

    public static final Color SURFACE =
            new Color(20, 35, 57);

    public static final Color SURFACE_LIGHT =
            new Color(29, 47, 72);

    // ==============================
    // WARNA BIRU NAVY
    // ==============================

    public static final Color PRIMARY =
            new Color(25, 55, 105);

    public static final Color PRIMARY_LIGHT =
            new Color(69, 132, 220);

    public static final Color PRIMARY_DARK =
            new Color(15, 35, 75);

    // ==============================
    // WARNA TEKS
    // ==============================

    public static final Color TEXT =
            new Color(240, 245, 255);

    public static final Color TEXT_SECONDARY =
            new Color(160, 175, 195);

    public static final Color TEXT_MUTED =
            new Color(110, 130, 155);

    // ==============================
    // WARNA STATUS
    // ==============================

    public static final Color SUCCESS =
            new Color(46, 204, 113);

    public static final Color WARNING =
            new Color(241, 196, 15);

    public static final Color DANGER =
            new Color(231, 76, 60);

    public static final Color INFO =
            new Color(52, 152, 219);

    // ==============================
    // WARNA BORDER
    // ==============================

    public static final Color BORDER =
            new Color(43, 59, 82);

    // ==============================
    // FONT
    // ==============================

    public static final String FONT_NAME = "Segoe UI";

    public static final Font FONT_REGULAR =
            new Font(FONT_NAME, Font.PLAIN, 13);

    public static final Font FONT_MEDIUM =
            new Font(FONT_NAME, Font.PLAIN, 14);

    public static final Font FONT_BOLD =
            new Font(FONT_NAME, Font.BOLD, 14);

    public static final Font FONT_TITLE =
            new Font(FONT_NAME, Font.BOLD, 24);

    public static final Font FONT_SUBTITLE =
            new Font(FONT_NAME, Font.BOLD, 18);

    // ==============================
    // BORDER
    // ==============================

    public static Border createPadding(int top, int left,
                                        int bottom, int right) {
        return BorderFactory.createEmptyBorder(
                top, left, bottom, right
        );
    }

    public static Border createLineBorder() {
        return BorderFactory.createLineBorder(BORDER);
    }
}

