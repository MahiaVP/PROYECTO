package ui;

import javax.swing.*;
import java.awt.*;
import arduino.ArduinoReader;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;

public class Principal {

    private JPanel mainPanel;
    private JLabel title;
    private RoundedLabel intro;
    private boolean alertaPhMostrada = false;
    private boolean alertaTempMostrada = false;
    private boolean alertaTdsMostrada = false;


    public Principal() {
        title = new JLabel();
        intro = new RoundedLabel();

        //Fondo e imágenes
        mainPanel = new Background.imgMainPanel("/images/river.jpg");
        mainPanel.setLayout(new BorderLayout());
        JPanel prototipoImg = new Background.imgMainPanel("/images/Prototipo2.jpg");
        prototipoImg.setBorder(BorderFactory.createLineBorder(Color.WHITE, 8));
        JPanel riverImg = new Background.imgMainPanel("/images/rioManzanaresc.jpg");

        //Título
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(0, 0, 0, 128));
        title.setText("BPSR-V1");

        //Intro panel
        JPanel introPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 100, 100));
        introPanel.setOpaque(false);

        intro.setHorizontalAlignment(SwingConstants.CENTER);
        intro.setForeground(Color.WHITE);
        intro.setOpaque(false);
        intro.setBackground(new Color(0, 0, 0, 128));
        intro.setPreferredSize(new Dimension(800, 500));
        intro.setText("""
            <html>
            <div style='width:500px'>
            <b>Conoce el estado de nuestros cuerpos hídricos en tiempo real.</b><br><br>
            Nuestra boya inteligente recopila datos sobre la calidad del agua mediante sensores
            especializados. La información obtenida se presenta de forma visual e interactiva,
            permitiendo comprender mejor las condiciones del ecosistema y promover acciones para
            su protección y conservación.
            </div>
            </html>
            """);
        intro.setFont(new Font("Arial", Font.PLAIN, 28));

        prototipoImg.setPreferredSize(new Dimension(439, 365));

        introPanel.add(intro);
        introPanel.add(prototipoImg);

        //Rio panel
        JPanel riverPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 100, 100));
        riverPanel.setOpaque(false);

        RoundedLabel river = new RoundedLabel();

        river.setHorizontalAlignment(SwingConstants.CENTER);
        river.setOpaque(false);
        river.setForeground(Color.WHITE);
        river.setBackground(new Color(0, 0, 0, 128));
        river.setPreferredSize(new Dimension(800, 500));
        river.setText("""
                <html>
                <div style='width:500px'>
                <b>Río Manzanares.</b><br><br>
                Es un río que nace en la sierra Nevada a 2300 metros sobre el nivel del mar y desemboca en el mar
                caribe, con una longitud estimada por diversas fuentes de entre 18 a 24 km. Este
                atraviesa Santa Marta y es uno de sus principales abastecimiento de agua dulce
                </div>
                </html>
                """
        );
        river.setFont(new Font("Arial", Font.PLAIN, 28));
        riverImg.setPreferredSize(new Dimension(440, 450));
        riverPanel.add(riverImg);
        riverPanel.add(river);

        ArduinoReader lector = new ArduinoReader();
        lector.iniciarLectura();

        double phNumber = lector.getPh();
        double tempNumber = lector.getTemperatura();
        double tdsNumber = lector.getTds();

        //Explicacion PH
        RoundedLabel introPh = new RoundedLabel();
        introPh.setForeground(Color.WHITE);
        introPh.setHorizontalAlignment(SwingConstants.CENTER);
        introPh.setAlignmentX(Component.CENTER_ALIGNMENT);
        introPh.setOpaque(false);
        introPh.setBackground(new Color(0, 0, 0, 128));
        introPh.setText("""
            <html>
            <div style='width:800px; text-align:center;'>
                <b>Nivel de pH</b><br><br>
            </div>
            </html>
            """);
        introPh.setFont(new Font("Arial", Font.BOLD, 28));

        RoundedLabel explicationPh = new RoundedLabel();
        explicationPh.setForeground(Color.WHITE);
        explicationPh.setHorizontalAlignment(SwingConstants.CENTER);
        explicationPh.setAlignmentX(Component.CENTER_ALIGNMENT);
        explicationPh.setOpaque(false);
        explicationPh.setBackground(new Color(0, 0, 0, 128));
        explicationPh.setText("""
                <html>
                <div style='width:800px'>
                <b>¿Qué mide?</b><br><br>
                Indica si el agua es más ácida o más alcalina.<br><br>
                <b>¿Por qué es importante?</b><br><br>
                Si el pH es demasiado alto o demasiado bajo, las plantas y
                los animales acuáticos pueden verse afectados. Un pH fuera de
                los valores adecuados dificulta la vida en el río y puede alterar
                el equilibrio del ecosistema.
                </div>
                </html>
                """);
        explicationPh.setFont(new Font("Arial", Font.PLAIN, 28));

        RoundedLabel phLabel = new RoundedLabel();
        RoundedLabel temp = new RoundedLabel();
        RoundedLabel tds = new RoundedLabel();

        //Cuadro PH
        JPanel mainPhPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 100, 100));
        mainPhPanel.setOpaque(false);

        JPanel phPanel = new RoundedPanel();
        phPanel.setOpaque(false);
        phPanel.setPreferredSize(new Dimension(400, 400));

        phLabel.setHorizontalAlignment(SwingConstants.CENTER);
        phLabel.setOpaque(false);
        phLabel.setForeground(Color.WHITE);
        phLabel.setBackground(new Color(0, 0, 0, 128));
        phLabel.setPreferredSize(new Dimension(400, 100));
        phLabel.setText(phNumber + "");
        phLabel.setFont(new Font("Arial", Font.PLAIN, 28));

        if(phNumber >= 6.5 && phNumber <= 8.5) {
            phPanel.setBackground(Color.GREEN);
        } else if ((phNumber >= 6.38 && phNumber < 6.5)||(phNumber > 8.5 && phNumber <= 9)) {
            phPanel.setBackground(Color.YELLOW);
        } else{
            phPanel.setBackground(Color.RED);
        }

        RoundedLabel pHValues = new RoundedLabel();
        pHValues.setForeground(Color.WHITE);
        pHValues.setHorizontalAlignment(SwingConstants.CENTER);
        pHValues.setAlignmentX(Component.CENTER_ALIGNMENT);
        pHValues.setOpaque(false);
        pHValues.setBackground(new Color(0, 0, 0, 155));
        pHValues.setText("""
                <html>
                <div style='width:800px'>
                <b>¿Qué significa esto?</b><br><br>
                <b><p style="color: green;">Si el cuadro es verde:</p></b>El pH se encuentra dentro
                del rango ideal (6.5 - 8.5), por lo que el agua es adecuada para su uso.<br><br>
                <b><p style="color: yellow;">Si el cuadro es amarillo:</p></b>El pH está cerca del 
                rango ideal, pero requiere seguimiento para garantizar que el agua continúe siendo segura.<br><br>
                <b><p style="color: red;">Si el cuadro es rojo:</p></b>El pH se encuentra fuera del rango 
                seguro. Se requiere atención inmediata. Evite utilizar el agua mientras el indicador 
                permanezca en rojo.<br><br>
                </div>
                </html>
                """);
        pHValues.setFont(new Font("Arial", Font.PLAIN, 28));


        mainPhPanel.add(phPanel);
        mainPhPanel.add(phLabel);

        //Explicacion TEMPERATURA
        RoundedLabel introTemp = new RoundedLabel();
        introTemp.setForeground(Color.WHITE);
        introTemp.setHorizontalAlignment(SwingConstants.CENTER);
        introTemp.setAlignmentX(Component.CENTER_ALIGNMENT);
        introTemp.setOpaque(false);
        introTemp.setBackground(new Color(0, 0, 0, 128));
        introTemp.setText("""
            <html>
            <div style='width:800px; text-align:center;'>
                <b>Temperatura</b><br><br>
            </div>
            </html>
            """);
        introTemp.setFont(new Font("Arial", Font.BOLD, 28));

        RoundedLabel explicationTemp = new RoundedLabel();
        explicationTemp.setForeground(Color.WHITE);
        explicationTemp.setHorizontalAlignment(SwingConstants.CENTER);
        explicationTemp.setAlignmentX(Component.CENTER_ALIGNMENT);
        explicationTemp.setOpaque(false);
        explicationTemp.setBackground(new Color(0, 0, 0, 128));
        explicationTemp.setText("""
                <html>
                <div style='width:800px'>
                <b>¿Qué mide?</b><br><br>
                Mide la temperatura del agua del río.<br><br>
                <b>¿Por qué es importante?</b><br><br>
                A temperaturas altas, el oxigeno en el agua disminuye más rápido debido
                a la evaporización del agua,
                mientras que en temperaturas bajas, el metabolismo de los seres vivos se ralentiza,
                afectando su desarrollo.
                </div>
                </html>
                """);
        explicationTemp.setFont(new Font("Arial", Font.PLAIN, 28));



        //Temperatura panel

        JPanel mainTempPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 100, 100));
        mainTempPanel.setOpaque(false);

        JPanel tempPanel = new RoundedPanel();
        tempPanel.setOpaque(false);
        tempPanel.setPreferredSize(new Dimension(400, 400));

        temp.setHorizontalAlignment(SwingConstants.CENTER);
        temp.setOpaque(false);
        temp.setForeground(Color.WHITE);
        temp.setBackground(new Color(0, 0, 0, 128));
        temp.setPreferredSize(new Dimension(400, 100));
        temp.setText(tempNumber + "");
        temp.setFont(new Font("Arial", Font.PLAIN, 28));

        if(tempNumber >= 22 && tempNumber <= 26) {
            tempPanel.setBackground(Color.GREEN);
        } else if ((tempNumber < 22)) {
            tempPanel.setBackground(Color.BLUE);
        } else{
            tempPanel.setBackground(Color.RED);
        }

        RoundedLabel tempValues = new RoundedLabel();
        tempValues.setForeground(Color.WHITE);
        tempValues.setHorizontalAlignment(SwingConstants.CENTER);
        tempValues.setAlignmentX(Component.CENTER_ALIGNMENT);
        tempValues.setOpaque(false);
        tempValues.setBackground(new Color(0, 0, 0, 155));
        tempValues.setText("""
                <html>
                <div style='width:800px'>
                <b>¿Qué significa esto?</b><br><br>
                <b><p style="color: green;">Si el cuadro es verde:</p></b>
                La temperatura del agua se encuentra dentro del rango ideal (23 °C - 26 °C),
                lo que favorece condiciones adecuadas para su calidad y equilibrio.<br><br>
                <b><p style="color: blue;">Si el cuadro es azul:</p></b>
                La temperatura del agua se encuentra por debajo del rango ideal.
                Aunque no representa un riesgo inmediato, se recomienda realizar un seguimiento para
                identificar posibles cambios en las condiciones del agua.<br><br>
                <b><p style="color: red;">Si el cuadro es rojo:</p></b>
                La temperatura del agua se encuentra por encima del rango ideal. Se requiere atención,
                ya que temperaturas elevadas pueden afectar la calidad del agua y las condiciones del
                ecosistema.
                </div>
                </html>
                """);
        tempValues.setFont(new Font("Arial", Font.PLAIN, 28));

        mainTempPanel.add(tempPanel);
        mainTempPanel.add(temp);

        //Explicacion TDS
        RoundedLabel introTDS = new RoundedLabel();
        introTDS.setForeground(Color.WHITE);
        introTDS.setHorizontalAlignment(SwingConstants.CENTER);
        introTDS.setAlignmentX(Component.CENTER_ALIGNMENT);
        introTDS.setOpaque(false);
        introTDS.setBackground(new Color(0, 0, 0, 128));
        introTDS.setText("""
            <html>
            <div style='width:800px; text-align:center;'>
                <b>TDS (Total de Sólidos Disueltos)</b><br><br>
            </div>
            </html>
            """);
        introTDS.setFont(new Font("Arial", Font.BOLD, 28));

        RoundedLabel explicationTDS = new RoundedLabel();
        explicationTDS.setForeground(Color.WHITE);
        explicationTDS.setHorizontalAlignment(SwingConstants.CENTER);
        explicationTDS.setAlignmentX(Component.CENTER_ALIGNMENT);
        explicationTDS.setOpaque(false);
        explicationTDS.setBackground(new Color(0, 0, 0, 128));
        explicationTDS.setText("""
                <html>
                <div style='width:800px'>
                <b>¿Qué mide?</b><br><br>
                La cantidad de sales, minerales y otros sólidos disueltos en el agua.<br><br>
                <b>¿Por qué es importante?</b><br><br>
                Niveles adecuados favorecen la salud del ecosistema acuático,
                mientras que concentraciones excesivas pueden afectar a peces y plantas.
                </div>
                </html>
                """);
        explicationTDS.setFont(new Font("Arial", Font.PLAIN, 28));



        //TDS panel

        JPanel mainTDSPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 100, 100));
        mainTDSPanel.setOpaque(false);

        JPanel tdsPanel = new RoundedPanel();
        tdsPanel.setOpaque(false);
        tdsPanel.setPreferredSize(new Dimension(400, 400));

        tds.setHorizontalAlignment(SwingConstants.CENTER);
        tds.setOpaque(false);
        tds.setForeground(Color.WHITE);
        tds.setBackground(new Color(0, 0, 0, 128));
        tds.setPreferredSize(new Dimension(400, 100));
        tds.setText(tdsNumber + "");
        tds.setFont(new Font("Arial", Font.PLAIN, 28));

        if(tdsNumber < 50) {
            tdsPanel.setBackground(Color.GREEN);
        } else if ((tdsNumber < 75)) {
            tdsPanel.setBackground(Color.YELLOW);
        } else{
            tdsPanel.setBackground(Color.RED);
        }

        RoundedLabel tdsValues = new RoundedLabel();
        tdsValues.setForeground(Color.WHITE);
        tdsValues.setHorizontalAlignment(SwingConstants.CENTER);
        tdsValues.setAlignmentX(Component.CENTER_ALIGNMENT);
        tdsValues.setOpaque(false);
        tdsValues.setBackground(new Color(0, 0, 0, 155));
        tdsValues.setText("""
                <html>
                <div style='width:800px'>
                <b>¿Qué significa esto?</b><br><br>
                <b><p style="color: green;">Si el cuadro es verde:</p></b>
                La concentración de sólidos disueltos totales (TDS) es inferior a 50,
                lo que indica una buena calidad del agua.<br><br>
                <b><p style="color: yellow;">Si el cuadro es amarillo:</p></b>
                La concentración de TDS se encuentra cerca del límite recomendado. Se recomienda
                realizar un seguimiento periódico de la calidad del agua.<br><br>
                <b><p style="color: red;">Si el cuadro es rojo:</p></b>
                La concentración de TDS supera el nivel recomendado. Se requiere atención inmediata,
                ya que la calidad del agua puede verse afectada.
                </div>
                </html>
                """);
        tdsValues.setFont(new Font("Arial", Font.PLAIN, 28));

        // Actualiza valores y colores cada 500 ms con lo que llega del Arduino
        Timer timer = new Timer(500, e -> {
            double ph = lector.getPh();
            double t = lector.getTemperatura();
            double s = lector.getTds();

            // Si todo vale 0, aún no han llegado datos del Arduino: no alertar
            boolean hayDatos = !(ph == 0 && t == 0 && s == 0);

            phLabel.setText(String.format("%.2f", ph));
            temp.setText(String.format("%.2f °C", t));
            tds.setText(String.format("%.0f ppm", s));

            // pH
            if (ph >= 6.5 && ph <= 8.5) {
                phPanel.setBackground(Color.GREEN);
                alertaPhMostrada = false;
            } else if ((ph >= 6.38 && ph < 6.5) || (ph > 8.5 && ph <= 9)) {
                phPanel.setBackground(Color.YELLOW);
                alertaPhMostrada = false;
            } else {
                phPanel.setBackground(Color.RED);
                if (hayDatos && !alertaPhMostrada) {
                    alertaPhMostrada = true;
                    if (ph > 9) {
                        mostrarAlerta("Alerta: pH muy alto",
                                "<b>El pH es demasiado alto (" + String.format("%.2f", ph) + ").</b><br><br>"
                                        + "<b>Posibles causas:</b> proliferación de algas, vertidos alcalinos "
                                        + "o descargas industriales.<br><br>"
                                        + "<b>Qué hacer:</b> evitar usar el agua, revisar posibles vertimientos "
                                        + "aguas arriba, tomar una muestra para análisis de laboratorio y "
                                        + "avisar a la autoridad ambiental.");
                    } else {
                        mostrarAlerta("Alerta: pH muy bajo",
                                "<b>El pH es demasiado bajo (" + String.format("%.2f", ph) + ").</b><br><br>"
                                        + "<b>Posibles causas:</b> descargas ácidas, drenajes de minería o "
                                        + "materia orgánica en descomposición.<br><br>"
                                        + "<b>Qué hacer:</b> evitar usar el agua, identificar y detener la "
                                        + "fuente del vertido, tomar una muestra para análisis y avisar a la "
                                        + "autoridad ambiental.");
                    }
                }
            }

            // Temperatura
            if (t >= 22 && t <= 26) {
                tempPanel.setBackground(Color.GREEN);
                alertaTempMostrada = false;
            } else if (t < 22) {
                tempPanel.setBackground(Color.BLUE);
                alertaTempMostrada = false;
            } else {
                tempPanel.setBackground(Color.RED);
                if (hayDatos && !alertaTempMostrada) {
                    alertaTempMostrada = true;
                    mostrarAlerta("Alerta: temperatura alta",
                            "<b>La temperatura del agua es demasiado alta ("
                                    + String.format("%.2f", t) + " °C).</b><br><br>"
                                    + "<b>Posibles causas:</b> poca sombra en las orillas, caudal bajo o "
                                    + "vertidos de agua caliente.<br><br>"
                                    + "<b>Qué puede pasar:</b> baja el oxígeno disuelto y se afectan los "
                                    + "peces y las plantas.<br><br>"
                                    + "<b>Qué hacer:</b> revisar si hay vertimientos cercanos y seguir "
                                    + "monitoreando el río.");
                }
            }

            // TDS
            if (s < 50) {
                tdsPanel.setBackground(Color.GREEN);
                alertaTdsMostrada = false;
            } else if (s < 75) {
                tdsPanel.setBackground(Color.YELLOW);
                alertaTdsMostrada = false;
            } else {
                tdsPanel.setBackground(Color.RED);
                if (hayDatos && !alertaTdsMostrada) {
                    alertaTdsMostrada = true;
                    mostrarAlerta("Alerta: sólidos disueltos altos",
                            "<b>Los sólidos disueltos son demasiado altos ("
                                    + String.format("%.0f", s) + " ppm).</b><br><br>"
                                    + "<b>Posibles causas:</b> aguas residuales, escorrentía agrícola o "
                                    + "vertidos industriales.<br><br>"
                                    + "<b>Qué hacer:</b> identificar y detener la fuente de contaminación, "
                                    + "evitar usar el agua y avisar a la autoridad ambiental.");
                }
            }

            phPanel.repaint();
            tempPanel.repaint();
            tdsPanel.repaint();
        });
        timer.start();


        mainTDSPanel.add(tdsPanel);
        mainTDSPanel.add(tds);



        //Integrantes panel
        RoundedLabel project = new RoundedLabel();
        project.setForeground(Color.WHITE);
        project.setHorizontalAlignment(SwingConstants.CENTER);
        project.setAlignmentX(Component.CENTER_ALIGNMENT);
        project.setOpaque(false);
        project.setBackground(new Color(0, 0, 0, 128));
        project.setText("""
                        <html>
                        <div style='width:1000px'>
                        <b>PROYECTO UNIVERSIDAD NACIONAL DE COLOMBIA SEDE BOGOTÁ.</b><br>
                        Jairo Andres Rubiano Triana, Maarja Jianella Veru Regino,
                        Mahia Alejandra Vanegas Parrado, Catalina Lara Montero, Emmanuel David Saez Doncel
                        </div>
                        </html>
                        """);
        project.setFont(new Font("Arial", Font.PLAIN, 22));



        //Panel de contenido
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);

        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(introPanel);
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(riverPanel);
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(centrar(introPh));
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(centrar(explicationPh));
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(mainPhPanel);
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(centrar(pHValues));
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(centrar(introTemp));
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(centrar(explicationTemp));
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(mainTempPanel);
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(centrar(tempValues));
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(centrar(introTDS));
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(centrar(explicationTDS));
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(mainTDSPanel);
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(centrar(tdsValues));
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(centrar(project));
        contentPanel.add(Box.createVerticalStrut(50));

        //Scroll
        JScrollPane scroll = new JScrollPane(
                contentPanel,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(scroll, BorderLayout.CENTER);

    }

    /** Envuelve un componente en una fila transparente que lo deja centrado horizontalmente. */
    private JPanel centrar(JComponent componente) {
        JPanel fila = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0)) {
            @Override
            public Dimension getMaximumSize() {
                // ocupa todo el ancho pero no se estira en alto
                return new Dimension(Integer.MAX_VALUE, getPreferredSize().height);
            }
        };
        fila.setOpaque(false);
        fila.add(componente);
        return fila;
    }

    /** Muestra una ventana de alerta sin congelar la actualización de los cuadros. */
    private void mostrarAlerta(String titulo, String mensaje) {
        SwingUtilities.invokeLater(() ->
                JOptionPane.showMessageDialog(
                        mainPanel,
                        "<html><div style='width:420px'>" + mensaje + "</div></html>",
                        titulo,
                        JOptionPane.WARNING_MESSAGE
                )
        );
    }

    public JPanel getMainPanel(){
        return mainPanel;
    }
}