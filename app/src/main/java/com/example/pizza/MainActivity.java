package com.example.pizza;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    //1 - Declaração das Variáveis
    EditText edtNome,edtEndereco;
    Spinner spinSaborPizza;
    RadioGroup rgTamanho;
    Switch swRefrigerante;
    RatingBar rbAvaliacao;
    Button btn_pedir;
    TextView txt_resultadonome, txt_resultadoendereco, txt_resultadopizza,txt_resultadorefri,txt_avaliacao,txt_resultadovalor;
    RadioButton rb_pequena,rb_media,rb_grande;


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
    //1 - Integração do XML com o JAVA
        edtNome = (EditText) findViewById(R.id.et_nome);
        edtEndereco = (EditText) findViewById(R.id.et_endereco);
        spinSaborPizza = (Spinner) findViewById(R.id.spin_sabor);
        rgTamanho = (RadioGroup) findViewById(R.id.rg_tamanho);
        swRefrigerante = (Switch) findViewById(R.id.sw_refrigerante);
        rbAvaliacao =(RatingBar) findViewById(R.id.rate_pedido);
        btn_pedir = (Button) findViewById(R.id.btn_pedir);
        txt_resultadonome = findViewById(R.id.txt_resultadonome);
        txt_resultadoendereco = findViewById(R.id.txt_resultadoendereco);
        txt_avaliacao = findViewById(R.id.txt_avaliacao);
        txt_resultadopizza = findViewById(R.id.txt_resultadopizza);
        txt_resultadorefri = findViewById(R.id.txt_resultadorefri);
        txt_resultadovalor = findViewById(R.id.txt_resultadovalor);
        rb_pequena = (RadioButton) findViewById(R.id.rb_pequena);
        rb_media = (RadioButton) findViewById(R.id.rb_media);
        rb_grande = (RadioButton) findViewById(R.id.rb_grande);


    }
    public void pedir(View view){
        String nomeDigitado = edtNome.getText().toString();
        txt_resultadonome.setText("Nome: " + nomeDigitado);
        String enderecoDigitado = edtEndereco.getText().toString();
        txt_resultadoendereco.setText("Endereço: " + enderecoDigitado);

        String saborEscolhido = spinSaborPizza.getSelectedItem().toString();
        txt_resultadopizza.setText(saborEscolhido);

        String tamanhoEscolhido = "";
        double valorPizza =0.0;
        int idRadioTamanhoEscolhido = rgTamanho.getCheckedRadioButtonId();

        if (idRadioTamanhoEscolhido == R.id.rb_pequena) {
            tamanhoEscolhido = "Pequena";
            valorPizza = valorPizza+25.00;

        } else if (idRadioTamanhoEscolhido == R.id.rb_media) {
            tamanhoEscolhido = "Média";
            valorPizza = valorPizza+38.00;

        } else if (idRadioTamanhoEscolhido == R.id.rb_grande) {
            tamanhoEscolhido = "Grande";
            valorPizza = valorPizza+45.00;
        } else {
            tamanhoEscolhido = "Inválido";
        }

        txt_resultadopizza.setText(saborEscolhido + "(" + tamanhoEscolhido +")");


        if(swRefrigerante.isChecked()){
            valorPizza = valorPizza+7.00;
        }
        String respRefri = swRefrigerante.isChecked() == true? "Refrigerante 2L - SIM" : "Refrigerante 2L - NÃO";
        txt_resultadorefri.setText(respRefri);

        txt_resultadovalor.setText(String.valueOf(valorPizza));;

        float avaliacaoEscolhida = rbAvaliacao.getRating();
        txt_avaliacao.setText(String.valueOf(avaliacaoEscolhida));


    }

}