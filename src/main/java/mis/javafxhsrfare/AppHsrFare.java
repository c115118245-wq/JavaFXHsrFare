/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package mis.javafxhsrfare;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AppHsrFare extends Application {

    @Override
    public void start(Stage stage) {
        HsrFare fareCalc = new HsrFare();

        Label lblFrom = new Label("起點站：");
        ComboBox<String> cboFrom = new ComboBox<>();
        cboFrom.getItems().addAll(fareCalc.getStations());
        cboFrom.setValue("台北");

        Label lblTo = new Label("終點站：");
        ComboBox<String> cboTo = new ComboBox<>();
        cboTo.getItems().addAll(fareCalc.getStations());
        cboTo.setValue("台中");

        Label lblCount = new Label("購買張數：");
        TextField txtCount = new TextField("1");

        CheckBox chkChild = new CheckBox("孩童票 (半價)");
        Button btnQuery = new Button("查詢");
        Label lblResult = new Label("請選擇起訖站並輸入張數");
        lblResult.getStyleClass().add("result-label");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(12);
        grid.setVgap(12);
        grid.setPadding(new Insets(25));

        grid.add(lblFrom, 0, 0);
        grid.add(cboFrom, 1, 0);
        grid.add(lblTo, 0, 1);
        grid.add(cboTo, 1, 1);
        grid.add(lblCount, 0, 2);
        grid.add(txtCount, 1, 2);
        grid.add(chkChild, 1, 3);
        grid.add(btnQuery, 1, 4);
        grid.add(lblResult, 0, 5, 2, 1);

      
        btnQuery.setOnAction(e -> {
            int from = cboFrom.getSelectionModel().getSelectedIndex();
            int to = cboTo.getSelectionModel().getSelectedIndex();

            if (from == to) {
                lblResult.setText("起點和終點不能相同");
                return;
            }

            try {
                int count = Integer.parseInt(txtCount.getText().trim());
                if (count <= 0) {
                    lblResult.setText("張數必須大於 0！");
                    return;
                }

                fareCalc.setTrip(from, to);
                boolean isChild = chkChild.isSelected();
                int unitFare = fareCalc.getFare(isChild);
                int totalFare = unitFare * count;

                String ticketType = isChild ? "孩童票" : "全票";
                lblResult.setText(String.format("%s %d 張，單張 %d 元，總價 %d 元",
                        ticketType, count, unitFare, totalFare));

            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入正確的數字張數！");
            }
        });

        Scene scene = new Scene(grid, 360, 300);
        var cssUrl = getClass().getResource("style.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        stage.setTitle("高鐵票價查詢");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}