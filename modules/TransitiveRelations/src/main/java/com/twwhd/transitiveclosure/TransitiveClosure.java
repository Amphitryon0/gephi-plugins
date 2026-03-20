/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.twwhd.transitiveclosure;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.Icon;
import org.gephi.datalab.spi.ManipulatorUI;
import org.gephi.datalab.spi.general.PluginGeneralActionsManipulator;
import org.openide.util.lookup.ServiceProvider;

/**
 * @author Amphitryon
 */
@ServiceProvider(service = PluginGeneralActionsManipulator.class)
public class TransitiveClosure implements PluginGeneralActionsManipulator {

    public void writeProgress(String step) {
        System.console().printf(step);
        System.out.println(step);
        System.err.println(step);
        Path path = FileSystems.getDefault().getPath("logs", "plugins.log");
        try {
            BufferedWriter writer = Files.newBufferedWriter(path);
            writer.write(step, 0, step.length());
        } catch (IOException ex) {
        }
        //System.exit(1);
    }
    
    @Override
    public void execute() {
        this.writeProgress("Executing");
    }

    @Override
    public String getName() {
        this.writeProgress("Getting name");
        return "Calculate transitive closure";
    }

    @Override
    public String getDescription() {
        this.writeProgress("Getting description");
        return "Calculates transitive closure";
    }

    @Override
    public boolean canExecute() {
        this.writeProgress("Checking executability");
        return true;
    }

    @Override
    public ManipulatorUI getUI() {
        this.writeProgress("Getting UI");
        return null;
    }

    @Override
    public int getType() {
        this.writeProgress("Getting type");    
        // I don't know yet what types there are.
        return 1;
    }

    @Override
    public int getPosition() {
        this.writeProgress("Getting position");
        return 1;
    }

    @Override
    public Icon getIcon() {
        this.writeProgress("Getting icon");
        return null;
    }
    
}
