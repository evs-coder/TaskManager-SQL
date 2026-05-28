package com.estudos.taskmanager.repository; 

import com.estudos.taskmanager.model.Task;
import com.estudos.taskmanager.config.DatabaseConfig;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class TaskRepository{   
    //1.Criando lista
    private final List<Task> tarefas = new ArrayList<>();

    //2.Salvar
    public void salvarSQL(Task tarefa){
        String sql = "INSERT INTO tasks (descricao, concluida) VALUES (?, ?)";
        try(Connection conn = DatabaseConfig.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1, tarefa.getDescricao());
                stmt.setBoolean(2, tarefa.isConcluida());
                stmt.executeUpdate();
            } catch (SQLException e){
                System.out.println("ERRO: Não foi possível salvar no banco de dados SQL.");
            }
    }

    //3.Remover
    public void remover(Task tarefa){
        String sql = "DELETE FROM tasks WHERE descricao = ?";
        try(Connection conn = DatabaseConfig.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){               
                stmt.setString(1, tarefa.getDescricao());
                stmt.executeUpdate();           
            } catch(SQLException e){
                System.out.println("ERRO: Não foi possível remover a tarefa do banco de dados.");
            }
    }

    //4.Atualizar status
    public void atualizarStatus(Task tarefa){
        String sql = "UPDATE tasks SET concluida = ? WHERE descricao = ?";
        try(Connection conn = DatabaseConfig.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setBoolean(1, tarefa.isConcluida());
                stmt.setString(2, tarefa.getDescricao());
                stmt.executeUpdate();
            } catch(SQLException e){
                System.out.println("ERRO: Não foi possível atualizar o status da tarefa.");
            }
    }

    //5.Carrega as tarefas do banco de dados em uma lista e a retorna.
    public List<Task> buscarTodas(){
        carregarSQL();
        return new ArrayList<>(tarefas);
    }

    public void carregarSQL(){
        tarefas.clear();
        String sql = "SELECT descricao, concluida FROM tasks ORDER BY concluida";
        try (Connection conn = DatabaseConfig.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    String descricao = rs.getString("descricao");
                    boolean concluida = rs.getBoolean("concluida");
                    tarefas.add(new Task(descricao, concluida));
                }
            } catch(SQLException e){
                System.out.println("ERRO: Não foi possível carregar banco de dados.");
            }
    }

}