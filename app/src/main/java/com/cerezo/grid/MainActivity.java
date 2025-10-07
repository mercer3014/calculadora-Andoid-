package com.cerezo.grid;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText pantalla;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        pantalla = findViewById(R.id.pantalla);
    }
    String num1 = "";
    String num2 = "";
    String op = "";
    double r;
    boolean mostrarResultado = false;

    public void resultado() {
        if (!num1.isEmpty() && !num2.isEmpty()) {
            double a = Double.parseDouble(num1);
            double b = Double.parseDouble(num2);

            switch (op) {
                case "+":
                    r = a + b;
                    break;
                case "-":
                    r = a - b;
                    break;
                case "*":
                    r = a * b;
                    break;
                case "/":
                    if (b == 0) {
                        pantalla.setText("error");
                        num1 = "";
                        num2 = "";
                        op = "";
                        return;
                    } else {
                        r = a / b;
                    }
                    break;
                case "p":
                    r = Math.pow(a, b);
                    break;
                case "r":
                    if (b == 0) {
                        pantalla.setText("Error");
                        num1 = "";
                        num2 = "";
                        op = "";
                        return;
                    } else {
                        r = Math.pow(a, 1.0 / b);
                    }
                    break;
                default:
                    return;
            }

            pantalla.setText(String.valueOf(r));
            num1 = String.valueOf(r);
            num2 = "";
            mostrarResultado = true;
        }
    }
    public void procesar1(View v) {
        if (mostrarResultado) {
            pantalla.setText("1");
            mostrarResultado = false;
        } else {
            pantalla.append("1");
        }
    }

    public void procesar2(View v) {
        if (mostrarResultado) {
            pantalla.setText("2");
            mostrarResultado = false;
        } else {
            pantalla.append("2");
        }
    }

    public void procesar3(View v) {
        if (mostrarResultado) {
            pantalla.setText("3");
            mostrarResultado = false;
        } else {
            pantalla.append("3");
        }
    }

    public void procesar4(View v) {
        if (mostrarResultado) {
            pantalla.setText("4");
            mostrarResultado = false;
        } else {
            pantalla.append("4");
        }
    }

    public void procesar5(View v) {
        if (mostrarResultado) {
            pantalla.setText("5");
            mostrarResultado = false;
        } else {
            pantalla.append("5");
        }
    }

    public void procesar6(View v) {
        if (mostrarResultado) {
            pantalla.setText("6");
            mostrarResultado = false;
        } else {
            pantalla.append("6");
        }
    }

    public void procesar7(View v) {
        if (mostrarResultado) {
            pantalla.setText("7");
            mostrarResultado = false;
        } else {
            pantalla.append("7");
        }
    }

    public void procesar8(View v) {
        if (mostrarResultado) {
            pantalla.setText("8");
            mostrarResultado = false;
        } else {
            pantalla.append("8");
        }
    }

    public void procesar9(View v) {
        if (mostrarResultado) {
            pantalla.setText("9");
            mostrarResultado = false;
        } else {
            pantalla.append("9");
        }
    }

    public void procesar0(View v) {
        if (mostrarResultado) {
            pantalla.setText("0");
            mostrarResultado = false;
        } else {
            pantalla.append("0");
        }
    }

    public void procesarSuma(View v) {
        String textoPantalla = pantalla.getText().toString();
        if (!op.isEmpty()) {
            if (!textoPantalla.isEmpty()) {
                num2 = textoPantalla;
                resultado();
            }
        } else {
            num1 = textoPantalla;
            pantalla.setText("");
        }
        op = "+";
    }

    public void procesarResta(View v) {
        String textoPantalla = pantalla.getText().toString();
        if (!op.isEmpty()) {
            if (!textoPantalla.isEmpty()) {
                num2 = textoPantalla;
                resultado();
            }
        } else {
            num1 = textoPantalla;
            pantalla.setText("");
        }
        op = "-";
    }

    public void procesarMultiplicacion(View v) {
        String textoPantalla = pantalla.getText().toString();
        if (!op.isEmpty()) {
            if (!textoPantalla.isEmpty()) {
                num2 = textoPantalla;
                resultado();
            }
        } else {
            num1 = textoPantalla;
            pantalla.setText("");
        }
        op = "*";
    }

    public void procesarDivision(View v) {
        String textoPantalla = pantalla.getText().toString();
        if (!op.isEmpty()) {
            if (!textoPantalla.isEmpty()) {
                num2 = textoPantalla;
                resultado();
            }
        } else {
            num1 = textoPantalla;
            pantalla.setText("");
        }
        op = "/";
    }

    public void procesarPow(View v) {
        String textoPantalla = pantalla.getText().toString();
        if (!op.isEmpty()) {
            if (!textoPantalla.isEmpty()) {
                num2 = textoPantalla;
                resultado();
            }
        } else {
            num1 = textoPantalla;
            pantalla.setText("");
        }
        op = "p";
    }

    public void procesarRaiz(View v) {
        String textoPantalla = pantalla.getText().toString();
        if (!op.isEmpty()) {
            if (!textoPantalla.isEmpty()) {
                num2 = textoPantalla;
                resultado();
            }
        } else {
            num1 = textoPantalla;
            pantalla.setText("");
        }
        op = "r";
    }

    public void procesarIgual(View v) {
        num2 = pantalla.getText().toString();
        resultado();
        op = ""; // termina la operación
    }

    public void procesarBorrar(View v) {
        String texto = pantalla.getText().toString();
        if (!texto.isEmpty()) {
            texto = texto.substring(0, texto.length() - 1);
            if (texto.isEmpty()) pantalla.setText("0");
            else pantalla.setText(texto);
        } else {
            pantalla.setText("0");
        }
    }

    public void procesarEliminar(View v) {
        pantalla.setText("");
        num1 = "";
        num2 = "";
        op = "";
        r = 0;
    }
}