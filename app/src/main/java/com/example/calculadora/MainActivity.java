package com.example.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView txtDisplay;
    private String currentNumber = "";
    private String operator = "";
    private String previousNumber = "";
    private boolean operatorPressed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtDisplay = findViewById(R.id.txtDisplay);

        // Configurar botones de números
        setupNumberButtons();

        // Configurar botones de operadores
        setupOperatorButtons();

        // Configurar botones especiales
        setupSpecialButtons();
    }

    private void setupNumberButtons() {
        int[] numberButtonIds = {
                R.id.cero, R.id.uno, R.id.dos, R.id.tres, R.id.cuatro,
                R.id.cinco, R.id.seis, R.id.siete, R.id.ocho, R.id.nueve
        };

        View.OnClickListener numberClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button button = (Button) v;
                String number = button.getText().toString();

                if (operatorPressed) {
                    currentNumber = number;
                    operatorPressed = false;
                } else {
                    if (currentNumber.equals("0")) {
                        currentNumber = number;
                    } else {
                        currentNumber += number;
                    }
                }
                updateDisplay();
            }
        };

        for (int id : numberButtonIds) {
            findViewById(id).setOnClickListener(numberClickListener);
        }
    }

    private void setupOperatorButtons() {
        findViewById(R.id.suma).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleOperator("+");
            }
        });

        findViewById(R.id.resta).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleOperator("-");
            }
        });

        findViewById(R.id.multiplicacion).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleOperator("*");
            }
        });

        findViewById(R.id.divide).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleOperator("/");
            }
        });

        findViewById(R.id.igual).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateResult();
            }
        });
    }

    private void setupSpecialButtons() {
        findViewById(R.id.limpiar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear();
            }
        });

        findViewById(R.id.punto).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!currentNumber.contains(".")) {
                    if (currentNumber.isEmpty() || operatorPressed) {
                        currentNumber = "0.";
                        operatorPressed = false;
                    } else {
                        currentNumber += ".";
                    }
                    updateDisplay();
                }
            }
        });

        findViewById(R.id.borrar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!currentNumber.isEmpty() && currentNumber.length() > 1) {
                    currentNumber = currentNumber.substring(0, currentNumber.length() - 1);
                } else {
                    currentNumber = "0";
                }
                updateDisplay();
            }
        });
    }

    private void handleOperator(String op) {
        if (!previousNumber.isEmpty() && !operatorPressed) {
            calculateResult();
        }

        previousNumber = currentNumber;
        operator = op;
        operatorPressed = true;
    }

    private void calculateResult() {
        if (previousNumber.isEmpty() || currentNumber.isEmpty() || operator.isEmpty()) {
            return;
        }

        try {
            double num1 = Double.parseDouble(previousNumber);
            double num2 = Double.parseDouble(currentNumber);
            double result = 0;

            switch (operator) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        txtDisplay.setText("Error");
                        return;
                    }
                    break;
            }

            // Formatear resultado para evitar decimales innecesarios
            if (result == (long) result) {
                currentNumber = String.valueOf((long) result);
            } else {
                currentNumber = String.valueOf(result);
            }

            previousNumber = "";
            operator = "";
            operatorPressed = true;
            updateDisplay();

        } catch (NumberFormatException e) {
            txtDisplay.setText("Error");
            clear();
        }
    }

    private void clear() {
        currentNumber = "";
        previousNumber = "";
        operator = "";
        operatorPressed = false;
        txtDisplay.setText("0");
    }

    private void updateDisplay() {
        if (currentNumber.isEmpty()) {
            txtDisplay.setText("0");
        } else {
            txtDisplay.setText(currentNumber);
        }
    }
}
