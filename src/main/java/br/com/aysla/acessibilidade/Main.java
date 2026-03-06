package br.com.aysla.acessibilidade;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;


public class Main {
    public static void main(String[] args) {
        String caminhoArquivo = "docs/teste.html";

        System.out.println("=====================================");
        System.out.println("   AUDITORIA DE ACESSIBILIDADE WEB   ");
        System.out.println("   Desenvolvido por: Aysla           ");
        System.out.println("=====================================\n");

        File arquivo = new File(caminhoArquivo);

        // Verifica se o arquivo existe
        if (!arquivo.exists()){
            System.out.println("ERRO: O arquivo " + caminhoArquivo + " não foi encontrado!");
            System.out.println("Certifique-se de que o arquivo 'teste.html' está dentro da pasta 'docs'.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))){
            String linha;
            int contadorLinha = 0;
            int falhas = 0;

            while((linha = br.readLine()) != null){
                contadorLinha++;
                String linhaMinuscula = linha.toLowerCase();

                //Procura a tag de imagem <img>
                if (linhaMinuscula.contains("<img")){

                    //verifica se falta o atributo alt=
                    if (!linhaMinuscula.contains("alt=")){
                        falhas++;
                        System.out.println("❌ FALHA NA LINHA " + contadorLinha);
                        System.out.println("   HTML: " + linha.trim());
                        System.out.println("   Dica: Adicione alt=\"descrição\" para acessibilidade.\n");
                    } else{
                        System.out.println("✅ Linha " + contadorLinha + ": Imagem ok.");
                    }
                }
            }
            System.out.println("=====================================");
            System.out.println("AUDITORIA CONCLUÍDA!");
            System.out.println("Total de falhas encontradas: " + falhas);
            System.out.println("=====================================");
        } catch (IOException e){
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
}