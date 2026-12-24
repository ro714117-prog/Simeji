package com.mykb;

import android.inputmethodservice.InputMethodService;
import android.view.KeyEvent;
import android.view.View;
import android.widget.*;

public class KB extends InputMethodService {
  static final String[] AR = {"ض ص ث ق ف غ ع ه خ ح ج", "ش س ي ب ل ا ت ن م ك ط", "ذ ئ ء ؤ ر ى ة و ز ظ د", "أ إ آ ، . ؟"};
  static final String[] EN = {"q w e r t y u i o p", "a s d f g h j k l", "⇧ z x c v b n m", ", . ? ! '"};
  static final String[] EMOJI = {"😀 😂 🤣 😊 😍 🥰 😘", "😎 🤔 😴 😭 😡 🥺 😅", "👍 👎 👏 🙏 💪 👀 🤝", "❤️ 💔 🔥 ✨ 🎉 🌹 ☕"};
  static final String[] KAO = {"(＾▽＾) (´▽`) ヽ(・∀・)ﾉ", "(╥﹏╥) (T_T) (｡•́︿•̀｡)", "(｀Д´) (¬_¬) (ಠ_ಠ)", "(♡˙︶˙♡) (づ￣ ³￣)づ (*/ω＼)", "¯\\_(ツ)_/¯ (・_・;) (⊙_⊙)"};
  String[] page = AR;
  boolean shift;
  LinearLayout root;

  @Override public View onCreateInputView() {
    root = new LinearLayout(this);
    root.setOrientation(LinearLayout.VERTICAL);
    root.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
    root.setFitsSystemWindows(true);
    draw();
    return root;
  }

  void draw() {
    root.removeAllViews();
    for (String line : page) {
      LinearLayout row = row();
      for (String k : line.split(" ")) {
        String t = shift && page == EN ? k.toUpperCase() : k;
        key(row, t, 1, v -> {
          if (t.equals("⇧")) { shift = !shift; draw(); }
          else type(t);
        });
      }
    }
    LinearLayout bar = row();
    key(bar, "عربي", 1, v -> show(AR));
    key(bar, "EN", 1, v -> show(EN));
    key(bar, "😀", 1, v -> show(EMOJI));
    key(bar, "^_^", 1, v -> show(KAO));
    key(bar, "␣", 3, v -> type(" "));
    key(bar, "⌫", 1, v -> sendDownUpKeyEvents(KeyEvent.KEYCODE_DEL));
    key(bar, "⏎", 1, v -> sendKeyChar('\n'));
  }

  void show(String[] p) { page = p; shift = false; draw(); }

  void type(String s) {
    if (getCurrentInputConnection() != null) getCurrentInputConnection().commitText(s, 1);
  }

  LinearLayout row() {
    LinearLayout r = new LinearLayout(this);
    root.addView(r);
    return r;
  }

  void key(LinearLayout row, String label, float weight, View.OnClickListener l) {
    Button b = new Button(this);
    b.setText(label);
    b.setAllCaps(false);
    b.setPadding(0, 0, 0, 0);
    b.setMinWidth(0);
    b.setMinimumWidth(0);
    b.setOnClickListener(l);
    row.addView(b, new LinearLayout.LayoutParams(0, -2, weight));
  }
}
