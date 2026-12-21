package com.example.donutgamble;

/** Local-only tracking state. It never sends packets or changes server outcomes. */
public final class GambleState {
    public enum Intent { NONE, WIN, LOSE }

    public static Intent nextIntent = Intent.NONE;
    public static int wins = 0;
    public static int losses = 0;
    public static int total = 0;
    public static boolean testMode = true;
    public static String lastResult = "No result recorded";
    public static final String[] hostSlots = new String[9];
    public static final String[] viewerSlots = new String[9];

    static { clearSlots(); }

    public static void clearSlots() {
        for (int i = 0; i < 9; i++) { hostSlots[i] = "?"; viewerSlots[i] = "?"; }
    }

    public static void captureSlot(int index, String name) {
        if (index >= 0 && index < 9) hostSlots[index] = name;
        else if (index >= 9 && index < 18) viewerSlots[index - 9] = name;
    }

    private GambleState() {}

    public static void setIntent(Intent intent) { nextIntent = intent; }

    public static void record(boolean won) {
        total++;
        if (won) wins++; else losses++;
        lastResult = won ? "WIN" : "LOSE";
        nextIntent = Intent.NONE;
    }

    public static void reset() {
        wins = losses = total = 0;
        nextIntent = Intent.NONE;
        lastResult = "No result recorded";
    }
}
