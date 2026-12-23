package com.lab.quicktools;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity {
    private final StringBuilder currentExpression = new StringBuilder();
    private TextInputEditText etUrl;
    private TextView tvExpression;
    private TextView tvResult;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initializeViews();
        setupCalculatorListeners();
        setupBrowserLauncher();
    }

    private void initializeViews() {
        this.tvExpression = (TextView) findViewById(R.id.tvExpression);
        this.tvResult = (TextView) findViewById(R.id.tvResult);
        this.etUrl = findViewById(R.id.etUrl);
    }

    private void setupCalculatorListeners() {
        int[] numberButtonIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};
        View.OnClickListener numListener = new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupCalculatorListeners_0(view);
            }
        };
        for (int id : numberButtonIds) {
            findViewById(id).setOnClickListener(numListener);
        }
        findViewById(R.id.btnDot).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupCalculatorListeners_1(view);
            }
        });
        findViewById(R.id.btnAdd).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupCalculatorListeners_2(view);
            }
        });
        findViewById(R.id.btnSubtract).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupCalculatorListeners_3(view);
            }
        });
        findViewById(R.id.btnMultiply).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupCalculatorListeners_4(view);
            }
        });
        findViewById(R.id.btnDivide).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupCalculatorListeners_5(view);
            }
        });
        findViewById(R.id.btnClear).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupCalculatorListeners_6(view);
            }
        });
        findViewById(R.id.btnBackspace).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupCalculatorListeners_7(view);
            }
        });
        findViewById(R.id.btnEquals).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupCalculatorListeners_8(view);
            }
        });
    }

    
    public  void handle_setupCalculatorListeners_0(View v) {
        MaterialButton btn = (MaterialButton) v;
        this.currentExpression.append(btn.getText().toString());
        updateDisplay();
    }

    
    public  void handle_setupCalculatorListeners_1(View v) {
        if (this.currentExpression.length() == 0 || isLastCharOperator()) {
            this.currentExpression.append("0.");
        } else if (!hasCurrentNumberDecimal()) {
            this.currentExpression.append(".");
        }
        updateDisplay();
    }

    
    public  void handle_setupCalculatorListeners_2(View v) {
        appendOperator("+");
    }

    
    public  void handle_setupCalculatorListeners_3(View v) {
        appendOperator("-");
    }

    
    public  void handle_setupCalculatorListeners_4(View v) {
        appendOperator("×");
    }

    
    public  void handle_setupCalculatorListeners_5(View v) {
        appendOperator("÷");
    }

    
    public  void handle_setupCalculatorListeners_6(View v) {
        this.currentExpression.setLength(0);
        this.tvExpression.setText("");
        this.tvResult.setText("0");
    }

    
    public  void handle_setupCalculatorListeners_7(View v) {
        if (this.currentExpression.length() > 0) {
            this.currentExpression.deleteCharAt(this.currentExpression.length() - 1);
            updateDisplay();
        }
    }

    
    public  void handle_setupCalculatorListeners_8(View v) {
        calculateResult();
    }

    private void appendOperator(String op) {
        if (this.currentExpression.length() == 0) {
            if (op.equals("-")) {
                this.currentExpression.append(op);
                updateDisplay();
                return;
            }
            return;
        }
        if (isLastCharOperator()) {
            this.currentExpression.deleteCharAt(this.currentExpression.length() - 1);
        }
        this.currentExpression.append(op);
        updateDisplay();
    }

    private boolean isLastCharOperator() {
        if (this.currentExpression.length() == 0) {
            return false;
        }
        char c = this.currentExpression.charAt(this.currentExpression.length() - 1);
        return c == '+' || c == '-' || c == 215 || c == 247;
    }

    private boolean hasCurrentNumberDecimal() {
        for (int i = this.currentExpression.length() - 1; i >= 0; i--) {
            char c = this.currentExpression.charAt(i);
            if (c != '+' && c != '-' && c != 215 && c != 247) {
                if (c == '.') {
                    return true;
                }
            } else {
                return false;
            }
        }
        return false;
    }

    private void updateDisplay() {
        this.tvExpression.setText(this.currentExpression.toString());
    }

    private void calculateResult() {
        String expr = this.currentExpression.toString();
        if (TextUtils.isEmpty(expr)) {
            this.tvResult.setText("0");
            return;
        }
        if (isLastCharOperator()) {
            this.tvResult.setText("Invalid Expression");
            return;
        }
        try {
            double result = evaluateBasicExpression(expr);
            double d = (long) result;
            TextView textView = this.tvResult;
            if (result != d) {
                textView.setText(String.format("%.4f", Double.valueOf(result)).replaceAll("0+$", "").replaceAll("\\.$", ""));
            } else {
                textView.setText(String.format("%d", Long.valueOf((long) result)));
            }
        } catch (ArithmeticException e) {
            this.tvResult.setText("Error: Div by 0");
        } catch (Exception e2) {
            this.tvResult.setText("Error: Invalid input");
        }
    }

    public static double evaluateBasicExpression(String expr) {
        char c;
        double res;
        List<Double> numbers = new ArrayList<>();
        List<Character> operators = new ArrayList<>();
        StringBuilder numBuffer = new StringBuilder();
        int i = 0;
        while (true) {
            c = 247;
            if (i >= expr.length()) {
                break;
            }
            char c2 = expr.charAt(i);
            if (c2 == '+' || c2 == '-' || c2 == 215 || c2 == 247) {
                if (i == 0 && c2 == '-') {
                    numBuffer.append(c2);
                } else {
                    numbers.add(Double.valueOf(Double.parseDouble(numBuffer.toString())));
                    numBuffer.setLength(0);
                    operators.add(Character.valueOf(c2));
                }
            } else {
                numBuffer.append(c2);
            }
            i++;
        }
        int i2 = numBuffer.length();
        if (i2 > 0) {
            numbers.add(Double.valueOf(Double.parseDouble(numBuffer.toString())));
        }
        if (numbers.size() != operators.size() + 1) {
            throw new IllegalArgumentException("Mismatched operands and operators");
        }
        int i3 = 0;
        while (i3 < operators.size()) {
            char op = operators.get(i3).charValue();
            if (op == 215 || op == c) {
                double left = numbers.get(i3).doubleValue();
                double right = numbers.get(i3 + 1).doubleValue();
                if (op == 215) {
                    res = left * right;
                } else {
                    if (right == 0.0d) {
                        throw new ArithmeticException("Division by zero");
                    }
                    res = left / right;
                }
                numbers.set(i3, Double.valueOf(res));
                numbers.remove(i3 + 1);
                operators.remove(i3);
            } else {
                i3++;
            }
            c = 247;
        }
        double total = numbers.get(0).doubleValue();
        for (int i4 = 0; i4 < operators.size(); i4++) {
            char op2 = operators.get(i4).charValue();
            double next = numbers.get(i4 + 1).doubleValue();
            if (op2 == '+') {
                total += next;
            } else if (op2 == '-') {
                total -= next;
            }
        }
        return total;
    }

    private void setupBrowserLauncher() {
        MaterialButton btnOpen = findViewById(R.id.btnOpenBrowser);
        btnOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupBrowserLauncher_0(view);
            }
        });
        findViewById(R.id.chipGoogle).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupBrowserLauncher_1(view);
            }
        });
        findViewById(R.id.chipWikipedia).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupBrowserLauncher_2(view);
            }
        });
        findViewById(R.id.chipAndroid).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupBrowserLauncher_3(view);
            }
        });
    }

    
    public  void handle_setupBrowserLauncher_0(View v) {
        openWebUrl();
    }

    
    public  void handle_setupBrowserLauncher_1(View v) {
        this.etUrl.setText("google.com");
        openWebUrl();
    }

    
    public  void handle_setupBrowserLauncher_2(View v) {
        this.etUrl.setText("wikipedia.org");
        openWebUrl();
    }

    
    public  void handle_setupBrowserLauncher_3(View v) {
        this.etUrl.setText("developer.android.com");
        openWebUrl();
    }

    
    private void openWebUrl() {
        String urlText = this.etUrl.getText() != null ? this.etUrl.getText().toString().trim() : "";
        if (TextUtils.isEmpty(urlText)) {
            Toast.makeText((Context) this, (CharSequence) "Please enter a valid website URL", 0).show();
            return;
        }
        if (!urlText.startsWith("http://") && !urlText.startsWith("https://")) {
            urlText = "https://" + urlText;
        }
        try {
            Intent browserIntent = new Intent("android.intent.action.VIEW", Uri.parse(urlText));
            startActivity(browserIntent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText((Context) this, (CharSequence) "No web browser app found on device", 1).show();
        } catch (Exception e2) {
            Toast.makeText((Context) this, (CharSequence) ("Failed to open URL: " + e2.getMessage()), 0).show();
        }
    }
}
