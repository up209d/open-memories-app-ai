package com.sony.imaging.app.pictureeffectplus.shooting.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.SeekBar;
import com.sony.imaging.app.fw.AppRoot;
import com.sony.imaging.app.pictureeffectplus.shooting.camera.PictureEffectPlusController;

/* loaded from: classes.dex */
public class VerticalSeekBar extends SeekBar {
    private static final String TAG = "VerticalSeekBar";
    public static boolean sISTouchEnable = false;
    private int mFirstPlateSelectedPosition;
    private UpdateGaugeText mListener;
    private int mSecondPlateSelectedPosition;

    public VerticalSeekBar(Context context) {
        super(context);
        this.mListener = null;
        this.mFirstPlateSelectedPosition = 0;
        this.mSecondPlateSelectedPosition = 0;
        setMax(32);
    }

    public VerticalSeekBar(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mListener = null;
        this.mFirstPlateSelectedPosition = 0;
        this.mSecondPlateSelectedPosition = 0;
        setMax(32);
    }

    public VerticalSeekBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mListener = null;
        this.mFirstPlateSelectedPosition = 0;
        this.mSecondPlateSelectedPosition = 0;
        setMax(32);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(h, w, oldh, oldw);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(heightMeasureSpec, widthMeasureSpec);
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onDraw(Canvas c) {
        c.rotate(-90.0f);
        c.translate(-getHeight(), 0.0f);
        super.onDraw(c);
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        sISTouchEnable = true;
        return false;
    }

    public void setListener(UpdateGaugeText listener) {
        if (listener != null) {
            this.mListener = listener;
        }
    }

    public void setFirstPlateSelectedPosition(int position) {
        this.mFirstPlateSelectedPosition = position;
    }

    public void setSecondPlateSelectedPosition(int position) {
        this.mSecondPlateSelectedPosition = position;
    }

    @Override // android.widget.AbsSeekBar, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Boolean isEventCall = false;
        switch (event.getScanCode()) {
            case AppRoot.USER_KEYCODE.UP /* 103 */:
            case AppRoot.USER_KEYCODE.SHUTTLE_RIGHT /* 522 */:
                isEventCall = true;
                changeValueUp(PictureEffectPlusController.getInstance().getPartColorCurrentPlate());
                break;
            case AppRoot.USER_KEYCODE.DOWN /* 108 */:
            case AppRoot.USER_KEYCODE.SHUTTLE_LEFT /* 523 */:
                changeValueDown(PictureEffectPlusController.getInstance().getPartColorCurrentPlate());
                isEventCall = true;
                break;
            default:
                setFocusable(false);
                break;
        }
        Log.i("onKeyDown", TAG + getProgress() + "....." + keyCode + "......." + event + ".....");
        return isEventCall.booleanValue();
    }

    public int moveUp() {
        Log.e("", "CHECKING MOVE UP");
        setProgress(getProgress() + 1);
        onSizeChanged(getWidth(), getHeight(), 0, 0);
        int progress = getProgress();
        if (this.mListener != null) {
            this.mListener.setGaugeText(progress);
        }
        return progress;
    }

    public int moveDown() {
        Log.e("", "CHECKING MOVE DOWN");
        setProgress(getProgress() - 1);
        onSizeChanged(getWidth(), getHeight(), 0, 0);
        int progress = getProgress();
        if (this.mListener != null) {
            this.mListener.setGaugeText(progress);
        }
        return progress;
    }

    public void setProgressLevel(int level) {
        Log.e("", "CHECKING setProgressLevel");
        if (level < 1) {
            level = 1;
        }
        setProgress(level);
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int progress) {
        super.setProgress(progress);
        onSizeChanged(getWidth(), getHeight(), 0, 0);
    }

    private void changeValueUp(int value) {
        switch (value) {
            case 1:
                if (this.mFirstPlateSelectedPosition != 6 && this.mFirstPlateSelectedPosition != 5) {
                    moveUp();
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                if (this.mSecondPlateSelectedPosition != 6 && this.mSecondPlateSelectedPosition != 5) {
                    moveUp();
                    return;
                }
                return;
        }
    }

    private void changeValueDown(int value) {
        switch (value) {
            case 1:
                if (this.mFirstPlateSelectedPosition != 6 && this.mFirstPlateSelectedPosition != 5) {
                    if (getProgress() > 1) {
                        moveDown();
                        return;
                    } else {
                        Log.e("", "DONT MOVE CURSOR");
                        return;
                    }
                }
                return;
            case 2:
            default:
                return;
            case 3:
                if (this.mSecondPlateSelectedPosition != 6 && this.mSecondPlateSelectedPosition != 5) {
                    if (getProgress() > 1) {
                        moveDown();
                        return;
                    } else {
                        Log.e("", "DONT MOVE CURSOR");
                        return;
                    }
                }
                return;
        }
    }
}
