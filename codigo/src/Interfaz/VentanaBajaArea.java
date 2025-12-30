/*
Juan Manuel Diaz - 327538
Franco Diaz  - 357834
*/
package Interfaz;

import Dominio.Area;
import Dominio.ResultadoOperacion;
import Dominio.Sistema;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JOptionPane;

public class VentanaBajaArea extends javax.swing.JFrame implements Observer {
    
    private Sistema modelo;

    public VentanaBajaArea(Sistema sis) {
        initComponents();
        this.modelo = sis;
        modelo.addObserver(this);
        refrescarLista();
        setLocationRelativeTo(null);
    }

    private void refrescarLista() {
        List<Area> todas = modelo.getAreasOrdenadasPorNombre();
        java.util.List<Area> filtradas = new java.util.ArrayList<>();

        for (int i = 0; i < todas.size(); i++) {
            Area a = todas.get(i);
            if (!a.tieneEmpleados()) {
                filtradas.add(a);
            }
        }

        listaAreas.setListData(filtradas.toArray(new Area[0]));
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listaAreas = new javax.swing.JList<>();
        jPanel1 = new javax.swing.JPanel();
        btnEliminar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Baaja de area");

        jLabel1.setText("Áreas sin empleados");

        jScrollPane1.setViewportView(listaAreas);

        jPanel1.setLayout(new java.awt.GridBagLayout());

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(126, 23, 147, 0);
        jPanel1.add(btnEliminar, gridBagConstraints);

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(126, 18, 147, 34);
        jPanel1.add(btnCancelar, gridBagConstraints);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        Area seleccion = listaAreas.getSelectedValue();

        boolean okSeleccion = true;

        if (seleccion == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un área.");
            okSeleccion = false;
        }

        if (okSeleccion) {
            int opcion = JOptionPane.showConfirmDialog(this,
                    "¿Está seguro de eliminar el área?",
                    "Confirmar",
                    JOptionPane.YES_NO_OPTION
            );
            if (opcion!=JOptionPane.YES_OPTION) {
                okSeleccion = false;
            }
        }
        
        if (okSeleccion) {
            ResultadoOperacion res = modelo.bajaArea(seleccion.getNombre());
            JOptionPane.showMessageDialog(this,res.getMensaje());
            
            if(res.isOk()){
                modelo.deleteObserver(this);
                dispose();
            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        modelo.deleteObserver(this);
        dispose();
    }//GEN-LAST:event_btnCancelarActionPerformed
    @Override
    public void update(Observable o, Object arg) {
        refrescarLista();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JList<Area> listaAreas;
    // End of variables declaration//GEN-END:variables
}
