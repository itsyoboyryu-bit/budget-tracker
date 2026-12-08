package com.ipon.tracker;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.Base64;

import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;

@CapacitorPlugin(name = "OcrPlugin")
public class OcrPlugin extends Plugin {
    private TextRecognizer recognizer;

    @PluginMethod
    public void recognize(final PluginCall call) {
        String b64 = call.getString("image");
        if (b64 == null) {
            call.reject("No image");
            return;
        }
        try {
            int comma = b64.indexOf(',');
            if (comma >= 0) b64 = b64.substring(comma + 1);
            byte[] bytes = Base64.decode(b64, Base64.DEFAULT);
            Bitmap bmp = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
            if (bmp == null) {
                call.reject("Bad image");
                return;
            }
            if (recognizer == null) {
                recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
            }
            InputImage img = InputImage.fromBitmap(bmp, 0);
            recognizer.process(img)
                .addOnSuccessListener(text -> {
                    JSObject out = new JSObject();
                    JSArray lines = new JSArray();
                    JSArray words = new JSArray();
                    for (Text.TextBlock b : text.getTextBlocks()) {
                        for (Text.Line l : b.getLines()) {
                            Rect r = l.getBoundingBox();
                            JSObject lo = new JSObject();
                            lo.put("text", l.getText());
                            lo.put("height", r != null ? r.height() : 0);
                            if (r != null) { lo.put("left", r.left); lo.put("top", r.top); lo.put("right", r.right); lo.put("bottom", r.bottom); }
                            lines.put(lo);
                            for (Text.Element e : l.getElements()) {
                                Rect er = e.getBoundingBox();
                                JSObject eo = new JSObject();
                                eo.put("text", e.getText());
                                eo.put("height", er != null ? er.height() : 0);
                                if (er != null) { eo.put("left", er.left); eo.put("top", er.top); eo.put("right", er.right); eo.put("bottom", er.bottom); }
                                words.put(eo);
                            }
                        }
                    }
                    out.put("text", text.getText());
                    out.put("lines", lines);
                    out.put("words", words);
                    call.resolve(out);
                })
                .addOnFailureListener(e -> call.reject("OCR failed: " + e.getMessage()));
        } catch (Exception e) {
            call.reject("OCR error: " + e.getMessage());
        }
    }
}
