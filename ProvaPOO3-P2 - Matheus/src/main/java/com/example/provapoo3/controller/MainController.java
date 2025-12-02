package com.example.provapoo3.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

import java.io.IOException;
import java.net.URL;

public class MainController {

    @FXML
    private TabPane tabPane;

    @FXML
    private void initialize() {
        // Carrega todas as abas automaticamente ao iniciar
        // Nota: A aba "Início" já vem do FXML, então carregamos as outras na sequência

        adicionarAba("Cursos", "/com/example/provapoo3/view/cadastro-curso-view.fxml", false);
        adicionarAba("Disciplinas", "/com/example/provapoo3/view/cadastro-disciplina-view.fxml", false);
        adicionarAba("Professores", "/com/example/provapoo3/view/cadastro-professor-view.fxml", false);
        adicionarAba("Turmas", "/com/example/provapoo3/view/cadastro-turma-view.fxml", false);

        // Força a seleção da primeira aba (Início) após carregar todas
        tabPane.getSelectionModel().select(0);
    }

    // Mantemos os métodos do menu caso você queira reabrir uma aba fechada acidentalmente
    @FXML
    private void handleCadastroCursos(ActionEvent event) {
        adicionarAba("Cursos", "/com/example/provapoo3/view/cadastro-curso-view.fxml", true);
    }

    @FXML
    private void handleCadastroDisciplinas(ActionEvent event) {
        adicionarAba("Disciplinas", "/com/example/provapoo3/view/cadastro-disciplina-view.fxml", true);
    }

    @FXML
    private void handleCadastroProfessores(ActionEvent event) {
        adicionarAba("Professores", "/com/example/provapoo3/view/cadastro-professor-view.fxml", true);
    }

    @FXML
    private void handleCadastroTurmas(ActionEvent event) {
        adicionarAba("Turmas", "/com/example/provapoo3/view/cadastro-turma-view.fxml", true);
    }

    /**
     * Método genérico para abrir uma nova aba.
     * @param selecionarAgora define se deve focar na aba assim que ela for criada.
     */
    private void adicionarAba(String titulo, String fxmlPath, boolean selecionarAgora) {
        // 1. Verifica se a aba já está aberta para não duplicar
        for (Tab tab : tabPane.getTabs()) {
            if (tab.getText().equals(titulo)) {
                if (selecionarAgora) {
                    tabPane.getSelectionModel().select(tab);
                }
                return;
            }
        }

        // 2. Carrega o FXML e cria a aba
        try {
            URL fxmlLocation = getClass().getResource(fxmlPath);
            if (fxmlLocation == null) {
                mostrarErro("Arquivo FXML não encontrado", "Caminho: " + fxmlPath);
                return;
            }

            FXMLLoader loader = new FXMLLoader(fxmlLocation);
            Node conteudo = loader.load();

            Tab novaAba = new Tab(titulo);
            novaAba.setContent(conteudo);
            // Define se a aba pode ser fechada (true) ou se é fixa (false)
            // Aqui deixei true para o usuário poder fechar se quiser limpar a tela
            novaAba.setClosable(true);

            tabPane.getTabs().add(novaAba);

            if (selecionarAgora) {
                tabPane.getSelectionModel().select(novaAba);
            }

        } catch (IOException e) {
            e.printStackTrace();
            mostrarErro("Erro ao carregar tela", "Não foi possível carregar " + titulo + ".\nErro: " + e.getMessage());
        }
    }

    private void mostrarErro(String titulo, String mensagem) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Erro");
        alert.setHeaderText(titulo);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}