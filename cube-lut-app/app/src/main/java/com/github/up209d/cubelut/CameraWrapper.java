package com.github.up209d.cubelut;

import android.view.SurfaceHolder;

import com.sony.scalar.hardware.CameraEx;

import java.io.IOException;

/**
 * Isolates all CameraEx references so the main activity class can be loaded
 * on devices where CameraEx doesn't exist (emulator/non-Sony).
 * This class is only instantiated when on a real Sony camera.
 */
public class CameraWrapper {
    private CameraEx cameraEx;

    public boolean open() {
        try {
            cameraEx = CameraEx.open(0, null);
            FileLogger.log("CAMERA", "Opened CameraEx");
            return true;
        } catch (Exception e) {
            cameraEx = null;
            FileLogger.logError("CAMERA", e);
            return false;
        }
    }

    public void release() {
        if (cameraEx != null) {
            try {
                cameraEx.release();
            } catch (Exception e) {
                FileLogger.logError("CAMERA", e);
            }
            cameraEx = null;
        }
    }

    public boolean isOpen() {
        return cameraEx != null;
    }

    public void startPreview(SurfaceHolder holder) throws IOException {
        if (cameraEx != null) {
            cameraEx.getNormalCamera().setPreviewDisplay(holder);
            cameraEx.getNormalCamera().startPreview();
        }
    }

    public void autoFocus() {
        if (cameraEx != null) {
            cameraEx.getNormalCamera().autoFocus(null);
        }
    }

    public void cancelAutoFocus() {
        if (cameraEx != null) {
            cameraEx.getNormalCamera().cancelAutoFocus();
        }
    }

    public void takePicture(android.hardware.Camera.PictureCallback callback) {
        if (cameraEx != null) {
            cameraEx.getNormalCamera().takePicture(null, null, callback);
        }
    }

    public Object getCameraEx() {
        return cameraEx;
    }
}
