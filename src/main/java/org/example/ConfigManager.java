package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ConfigManager {
    private final String nomeArquivo;
    private final Gson gson;

    public ConfigManager(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
        //O Gson cria um objeto Gson configurado
        //setPrettyPrinting faz o JSON salvo ficar formatado (indentado)
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }
    public ConfiguracoesJogo carregar(){
        File arquivo = new File(this.nomeArquivo);
        if (!arquivo.exists()) {
            System.out.println("Arquivo de Configuração não encontrado. " + "Usando valores padrão");
            return new ConfiguracoesJogo();
        }try(FileReader reader = new FileReader(this.nomeArquivo)) {
            ConfiguracoesJogo config = gson.fromJson(reader, ConfiguracoesJogo.class);
            return (config != null) ? config : new ConfiguracoesJogo();
        }catch(IOException | JsonSyntaxException e){
            System.out.println("Erro ao carregar o arquivo de configuração de " +
                    "configuração JSON: " + e.getMessage() );
            return new ConfiguracoesJogo();
        }
    }
    public void salvar(ConfiguracoesJogo config){
        try(FileWriter writer = new FileWriter(this.nomeArquivo)) {
            gson.toJson(config, writer);
        }catch (IOException e){
            System.out.println("Erro ao salvar o arquivo de " +
                    " configuração JSON: " + e.getMessage() );
        }
    }
}
