package com.sony.imaging.app.util;

import java.util.HashMap;

/* loaded from: classes.dex */
public class BeepUtilityRsrcTable {
    public static final String BEEP_ID_BACK_CANCEL = "BEEP_ID_BACK_CANCEL";
    public static final String BEEP_ID_BACK_CANCEL_TP = "BEEP_ID_BACK_CANCEL_TP";
    public static final String BEEP_ID_CAUTION = "BEEP_ID_CAUTION";
    public static final String BEEP_ID_FIN_LONG_PROCESS = "BEEP_ID_FIN_LONG_PROCESS";
    public static final String BEEP_ID_FOCUSLOCK = "BEEP_ID_FOCUSLOCK";
    public static final String BEEP_ID_MENU_OFF = "BEEP_ID_MENU_OFF";
    public static final String BEEP_ID_MENU_ON = "BEEP_ID_MENU_ON";
    public static final String BEEP_ID_MOVE_DOWN = "BEEP_ID_MOVE_DOWN";
    public static final String BEEP_ID_MOVE_LEFT = "BEEP_ID_MOVE_LEFT";
    public static final String BEEP_ID_MOVE_RIGHT = "BEEP_ID_MOVE_RIGHT";
    public static final String BEEP_ID_MOVE_UP = "BEEP_ID_MOVE_UP";
    public static final String BEEP_ID_NONE = "BEEP_ID_NONE";
    public static final String BEEP_ID_OFF = "BEEP_ID_OFF";
    public static final String BEEP_ID_ON = "BEEP_ID_ON";
    public static final String BEEP_ID_OPTION_OFF = "BEEP_ID_OPTION_OFF";
    public static final String BEEP_ID_OPTION_ON = "BEEP_ID_OPTION_ON";
    public static final String BEEP_ID_RECSTART = "BEEP_ID_RECSTART";
    public static final String BEEP_ID_RECSTOP = "BEEP_ID_RECSTOP";
    public static final String BEEP_ID_SELECT = "BEEP_ID_SELECT";
    public static final String BEEP_ID_SELFTIMER = "BEEP_ID_SELFTIMER";
    public static final String BEEP_ID_SELFTIMER_2SEC = "BEEP_ID_SELFTIMER_2SEC";
    public static final String BEEP_ID_SHA = "BEEP_ID_SHA";
    public static final String BEEP_ID_SWITCH_MODE = "BEEP_ID_SWITCH_MODE";
    public static final String BEEP_ID_TAP = "BEEP_ID_TAP";
    public static final HashMap<String, String> BEEP_ID_TO_RSRC = new HashMap<String, String>() { // from class: com.sony.imaging.app.util.BeepUtilityRsrcTable.1
        {
            put(BeepUtilityRsrcTable.BEEP_ID_FOCUSLOCK, "focuslock");
            put(BeepUtilityRsrcTable.BEEP_ID_RECSTART, "rec_start");
            put(BeepUtilityRsrcTable.BEEP_ID_RECSTOP, "rec_stop");
            if (Environment.isNewBizDevice()) {
                put(BeepUtilityRsrcTable.BEEP_ID_CAUTION, "caution");
            }
            if (Environment.isNewBizDeviceActionCam()) {
                put(BeepUtilityRsrcTable.BEEP_ID_SELECT, "t_select");
                put(BeepUtilityRsrcTable.BEEP_ID_MOVE_LEFT, BeepUtilityRsrcTable.BEEP_ID_MOVE_LEFT);
                put(BeepUtilityRsrcTable.BEEP_ID_MOVE_RIGHT, BeepUtilityRsrcTable.BEEP_ID_MOVE_RIGHT);
            }
            put(BeepUtilityRsrcTable.BEEP_ID_SELFTIMER, "selftimer_remoterelease");
            put(BeepUtilityRsrcTable.BEEP_ID_SELFTIMER_2SEC, "selftimer_2sec");
            if (Environment.isNewBizDeviceActionCam()) {
                put(BeepUtilityRsrcTable.BEEP_ID_FIN_LONG_PROCESS, BeepUtilityRsrcTable.BEEP_ID_FIN_LONG_PROCESS);
            }
            put(BeepUtilityRsrcTable.BEEP_ID_SHA, BeepUtilityRsrcTable.BEEP_ID_SHA);
        }
    };
    public static final String BEEP_ID_WHEEL_DOWN = "BEEP_ID_WHEEL_DOWN";
    public static final String BEEP_ID_WHEEL_UP = "BEEP_ID_WHEEL_UP";

    private BeepUtilityRsrcTable() {
    }
}
