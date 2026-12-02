package controlador;

import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.query.Query;
import java.awt.BasicStroke;
import modelo.GraficosEstyTut;
import modelo.Estudiante;
import modelo.Tutor;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import java.awt.Color;
import java.awt.Dimension;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.labels.ItemLabelAnchor;
import org.jfree.chart.labels.ItemLabelPosition;
import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.plot.PiePlot;
import org.jfree.ui.TextAnchor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.swing.JPanel;
import modelo.NivelEducativoEstu;
import modelo.Tutoria;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;
import org.jfree.ui.RectangleEdge;
import org.jfree.ui.RectangleInsets;

public class GraficosCRUD {

    public GraficosEstyTut obtenerGraficosEstyTut() {
        ObjectContainer base = Db4o.openFile(modelo.Configuracion.rutaBaseDatos());
        System.out.println("Abriendo base de datos");

        GraficosEstyTut graficosEstyTut = new GraficosEstyTut();

        try {
            Query queryTutores = base.query();
            queryTutores.constrain(Tutor.class);
            int totalTutores = queryTutores.execute().size();
            graficosEstyTut.setTotalTutores(totalTutores);

            Query queryEstudiantes = base.query();
            queryEstudiantes.constrain(Estudiante.class);
            int totalEstudiantes = queryEstudiantes.execute().size();
            graficosEstyTut.setTotalEstudiantes(totalEstudiantes);

            System.out.println("Tutores encontrados: " + totalTutores);
            System.out.println("Estudiantes encontrados: " + totalEstudiantes);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            base.close();
        }

        return graficosEstyTut;
    }

    public JFreeChart crearGraficoBarrasVerticales(GraficosEstyTut graficosEstyTut) {
        System.out.println("Entrando a crearGraficoBarrasVerticales");
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(graficosEstyTut.getTotalTutores(), "Tutores", "Tutores");
        dataset.addValue(graficosEstyTut.getTotalEstudiantes(), "Estudiantes", "Estudiantes");

        JFreeChart chart = ChartFactory.createBarChart(
                "Número de Usuarios", "Tipo", "Cantidad", dataset,
                PlotOrientation.VERTICAL, true, true, false);

        CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setRangeGridlinePaint(Color.GRAY);

        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, Color.BLUE);
        renderer.setSeriesPaint(1, Color.RED);
        renderer.setDrawBarOutline(false);
        renderer.setMaximumBarWidth(0.2); // Ajuste del grosor de las barras

        CategoryAxis domainAxis = plot.getDomainAxis();
        domainAxis.setCategoryLabelPositions(CategoryLabelPositions.DOWN_90); // Mantener etiquetas alineadas
        domainAxis.setLowerMargin(0.10); // Eliminar margen inferior
        domainAxis.setUpperMargin(0.10); // Eliminar margen superior

        // Generador de etiquetas personalizado
        renderer.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator(
                "{1}: ({2})", NumberFormat.getNumberInstance(), NumberFormat.getPercentInstance()));
        renderer.setBaseItemLabelsVisible(true);

        // Ajustar la posición de las etiquetas de los valores
        renderer.setBasePositiveItemLabelPosition(new ItemLabelPosition(
                ItemLabelAnchor.CENTER, TextAnchor.CENTER)); // Posición dentro de las barras
        renderer.setItemLabelAnchorOffset(5.0); // Desplazamiento de la etiqueta

        // Ajuste fino para que las etiquetas no se vean desfasadas
        plot.getRangeAxis().setUpperMargin(0.1); // Agrega más espacio en el eje Y

        System.out.println("Gráfico de Barras Verticales creado");
        return chart;
    }

    public JFreeChart crearGraficoBarrasHorizontales(GraficosEstyTut graficosEstyTut) {
        System.out.println("Entrando a crearGraficoBarrasHorizontales");
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(graficosEstyTut.getTotalTutores(), "Tutores", "Tutores");
        dataset.addValue(graficosEstyTut.getTotalEstudiantes(), "Estudiantes", "Estudiantes");

        JFreeChart chart = ChartFactory.createBarChart(
                "Número de Usuarios",
                "Tipo",
                "Cantidad",
                dataset,
                PlotOrientation.HORIZONTAL,
                false, true, false);

        CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setRangeGridlinePaint(Color.GRAY);

        BarRenderer renderer = (BarRenderer) plot.getRenderer();

        // Asignar colores a las series
        renderer.setSeriesPaint(0, Color.BLUE); // Color amarillo para Tutores
        renderer.setSeriesPaint(1, Color.RED); // Color rojo para Estudiantes

        renderer.setDrawBarOutline(false);
        renderer.setMaximumBarWidth(0.2); // Ajuste del grosor de las barras

        CategoryAxis domainAxis = plot.getDomainAxis();
        domainAxis.setCategoryLabelPositions(CategoryLabelPositions.DOWN_90); // Mantener etiquetas alineadas
        domainAxis.setLowerMargin(0.10); // Eliminar margen inferior
        domainAxis.setUpperMargin(0.10); // Eliminar margen superior

        // Generador de etiquetas personalizado
        renderer.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator(
                "{1}: {2}", NumberFormat.getNumberInstance(), NumberFormat.getPercentInstance()));
        renderer.setBaseItemLabelsVisible(true);

        // Ajustar la posición de las etiquetas de los valores
        renderer.setBasePositiveItemLabelPosition(new ItemLabelPosition(
                ItemLabelAnchor.CENTER, TextAnchor.CENTER)); // Posición dentro de las barras
        renderer.setItemLabelAnchorOffset(5.0); // Desplazamiento de la etiqueta

        // Ajuste fino para que las etiquetas no se vean desfasadas
        domainAxis.setCategoryMargin(0.15); // Ajuste fino para que no se vean desfasadas
        // Evitar que los valores sean cortados
        NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
        rangeAxis.setUpperMargin(0.1); // Agrega más espacio en el eje X

        System.out.println("Gráfico de Barras Horizontales creado");
        return chart;
    }

    public JFreeChart crearGraficoPastel(GraficosEstyTut graficosEstyTut) {
        System.out.println("Entrando a crearGraficoPastel");
        DefaultPieDataset dataset = new DefaultPieDataset();
        dataset.setValue("Tutores", graficosEstyTut.getTotalTutores());
        dataset.setValue("Estudiantes", graficosEstyTut.getTotalEstudiantes());

        JFreeChart chart = ChartFactory.createPieChart(
                "Distribución de Usuarios", dataset, true, true, false);

        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setSectionPaint("Tutores", Color.BLUE);
        plot.setSectionPaint("Estudiantes", Color.RED);

        plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0}: {1} ({2})", NumberFormat.getNumberInstance(), NumberFormat.getPercentInstance()));

        System.out.println("Gráfico de Pastel creado y personalizado");
        return chart;
    }

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
// Método para generar gráfico de pastel para sexo de estudiantes
    private List<Color> generarColoresAleatorios(int cantidad) {
        List<Color> colores = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < cantidad; i++) {
            colores.add(new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256)));
        }
        return colores;
    }

    public JPanel crearGraficoPastelSexoEstudiantes() {
        EstudianteCRUD estudianteCRUD = new EstudianteCRUD();
        DefaultPieDataset dataset = new DefaultPieDataset();
        List<Estudiante> estudiantes = estudianteCRUD.listarEstudiantes();
        Map<String, Integer> conteoSexo = new HashMap<>();

        // Contar la cantidad de estudiantes por sexo
        for (Estudiante est : estudiantes) {
            conteoSexo.put(est.getSexo(), conteoSexo.getOrDefault(est.getSexo(), 0) + 1);
        }

        // Llenar el dataset con los datos recopilados
        for (Map.Entry<String, Integer> entry : conteoSexo.entrySet()) {
            dataset.setValue(entry.getKey(), entry.getValue());
        }

        // Crear el gráfico de pastel
        JFreeChart chart = ChartFactory.createPieChart(
                "Distribución de Sexo de Estudiantes",
                dataset,
                true, // Mostrar leyenda
                true, // Usar tooltips
                false // No usar URLs
        );

        // Personalizar el gráfico
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0}: {1} ({2}%)"));
        plot.setInsets(new RectangleInsets(10.0, 10.0, 10.0, 10.0));

        // Asignar colores fijos a las secciones
        plot.setSectionPaint("Masculino", Color.BLUE);
        plot.setSectionPaint("Femenino", Color.RED);

        // Ajustar el tamaño del gráfico
        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new java.awt.Dimension(1050, 500));

        return panel;
    }

    public JPanel crearGraficoPastelEdadEstudiantes() {
        EstudianteCRUD estudianteCRUD = new EstudianteCRUD();
        DefaultPieDataset dataset = new DefaultPieDataset();
        List<Estudiante> estudiantes = estudianteCRUD.listarEstudiantes();
        Map<Integer, Integer> conteoEdades = new HashMap<>();

        // Contar la cantidad de estudiantes por edad
        for (Estudiante est : estudiantes) {
            conteoEdades.put(est.getEdad(), conteoEdades.getOrDefault(est.getEdad(), 0) + 1);
        }

        // Llenar el dataset con los datos recopilados
        for (Map.Entry<Integer, Integer> entry : conteoEdades.entrySet()) {
            dataset.setValue(entry.getKey().toString(), entry.getValue());
        }

        // Crear el gráfico de pastel
        JFreeChart chart = ChartFactory.createPieChart(
                "Distribución de Edad de Estudiantes",
                dataset,
                true, // Mostrar leyenda
                true, // Usar tooltips
                false // No usar URLs
        );

        // Personalizar el gráfico
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0}: {1} ({2}%)"));
        plot.setInsets(new RectangleInsets(10.0, 10.0, 10.0, 10.0));

        // Asignar colores aleatorios a las edades sin repetirse
        List<Color> colores = generarColoresAleatorios(dataset.getItemCount());
        int index = 0;
        Iterator<Comparable<?>> iterator = dataset.getKeys().iterator();
        while (iterator.hasNext()) {
            Comparable<?> edad = iterator.next();
            plot.setSectionPaint(edad, colores.get(index));
            index++;
        }

        // Ajustar el tamaño del gráfico
        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new java.awt.Dimension(1050, 500));

        return panel;
    }

    public JPanel crearGraficoPastelNivelEducativoEstudiantes() {
        EstudianteCRUD estudianteCRUD = new EstudianteCRUD();
        DefaultPieDataset dataset = new DefaultPieDataset();
        List<Estudiante> estudiantes = estudianteCRUD.listarEstudiantes();
        Map<NivelEducativoEstu, Integer> conteoNivel = new HashMap<>();

        // Contar la cantidad de estudiantes por nivel educativo
        for (Estudiante est : estudiantes) {
            conteoNivel.put(est.getNivelEducativo(), conteoNivel.getOrDefault(est.getNivelEducativo(), 0) + 1);
        }

        // Llenar el dataset con los datos recopilados
        for (Map.Entry<NivelEducativoEstu, Integer> entry : conteoNivel.entrySet()) {
            dataset.setValue(entry.getKey().toString(), entry.getValue());
        }

        // Crear el gráfico de pastel
        JFreeChart chart = ChartFactory.createPieChart(
                "Distribución de Nivel Educativo de Estudiantes",
                dataset,
                true, // Mostrar leyenda
                true, // Usar tooltips
                false // No usar URLs
        );

        // Personalizar el gráfico
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0}: {1} ({2}%)"));
        plot.setInsets(new RectangleInsets(10.0, 10.0, 10.0, 10.0));

        // Asignar colores fijos a los niveles educativos
        plot.setSectionPaint("Educación inicial", Color.CYAN);
        plot.setSectionPaint("Educación general básica", Color.GREEN);
        plot.setSectionPaint("Bachillerato", Color.ORANGE);

        // Crear el ChartPanel y ajustar su tamaño
        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new java.awt.Dimension(1050, 500)); // Ajusta el tamaño

        return panel;
    }

    public JPanel crearGraficoPastelEstadoTutoria() {
        TutoriaCRUD tutoriaCRUD = new TutoriaCRUD();
        DefaultPieDataset dataset = new DefaultPieDataset();
        List<Tutoria> tutorias = tutoriaCRUD.listarTutorias();
        Map<String, Integer> conteoEstado = new HashMap<>();

        // Contar la cantidad de tutorías por estado
        for (Tutoria tutoria : tutorias) {
            conteoEstado.put(tutoria.getEstado(), conteoEstado.getOrDefault(tutoria.getEstado(), 0) + 1);
        }

        // Llenar el dataset con los datos
        for (Map.Entry<String, Integer> entry : conteoEstado.entrySet()) {
            dataset.setValue(entry.getKey(), entry.getValue());
        }

        // Crear el gráfico de pastel
        JFreeChart chart = ChartFactory.createPieChart(
                "Distribución de Estado de Tutoría",
                dataset,
                true, // Incluir leyenda
                true, // Incluir tooltips
                false // No usar URLs
        );

        // Personalizar colores y etiquetas
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0}: {1} ({2}%)"));
        plot.setInsets(new RectangleInsets(10.0, 10.0, 10.0, 10.0));

        // Asignar colores a los estados de tutoría
        Iterator<Comparable<?>> iterator = dataset.getKeys().iterator();
        while (iterator.hasNext()) {
            Comparable<?> key = iterator.next();
            String estado = key.toString().trim().toLowerCase(); // Limpiar y convertir a minúsculas

            System.out.println("Clave: " + key.toString()); // Imprime la clave para verificar

            switch (estado) {
                case "pendiente":
                    plot.setSectionPaint(key, Color.YELLOW);
                    break;
                case "aceptada":
                    plot.setSectionPaint(key, Color.GREEN);
                    break;
                case "rechazado":
                    plot.setSectionPaint(key, Color.RED);
                    break;
                case "finalizada":
                    plot.setSectionPaint(key, Color.BLUE);
                    break;
                default: // Para manejar estados desconocidos (opcional)
                    plot.setSectionPaint(key, Color.GRAY); // Color por defecto
            }
        }

        // Ubicar la leyenda a la derecha
        chart.getLegend().setPosition(RectangleEdge.RIGHT); // Usa RectangleEdge.RIGHT

        // Crear el ChartPanel y ajustar su tamaño
        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new Dimension(1050, 500));

        return panel;
    }

    public JPanel crearGraficoBarrasSexoEstudiantes() {
        EstudianteCRUD estudianteCRUD = new EstudianteCRUD();
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        List<Estudiante> estudiantes = estudianteCRUD.listarEstudiantes();
        Map<String, Integer> conteoSexo = new HashMap<>();

        // Contar la cantidad de estudiantes por sexo
        for (Estudiante est : estudiantes) {
            conteoSexo.put(est.getSexo(), conteoSexo.getOrDefault(est.getSexo(), 0) + 1);
        }

        // Llenar el dataset con los datos, asignando un nombre de serie diferente a cada sexo
        for (Map.Entry<String, Integer> entry : conteoSexo.entrySet()) {
            dataset.addValue(entry.getValue(), entry.getKey(), entry.getKey()); // Usamos el sexo como nombre de serie y de categoría
        }

        // Crear el gráfico de barras
        JFreeChart chart = ChartFactory.createBarChart(
                "Distribución de Sexo de Estudiantes",
                "Sexo",
                "Cantidad",
                dataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        // Ajustar espaciado y ancho de barras
        CategoryPlot plot = chart.getCategoryPlot();
        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setItemMargin(0.1);
        renderer.setMaximumBarWidth(0.1);

        // Colores personalizados para las barras
        renderer.setSeriesPaint(0, Color.CYAN); // Sexo Masculino
        renderer.setSeriesPaint(1, Color.MAGENTA); // Sexo Femenino

        // Ajustar márgenes para evitar corte
        plot.setInsets(new RectangleInsets(10.0, 10.0, 10.0, 10.0));

        // Mostrar las etiquetas de cantidad sobre las barras
        renderer.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator());
        renderer.setBaseItemLabelsVisible(true);
        renderer.setBasePositiveItemLabelPosition(new ItemLabelPosition(ItemLabelAnchor.OUTSIDE12, TextAnchor.BASELINE_CENTER));

        // Asegurarse de que la leyenda se muestra correctamente
        chart.getLegend().setPosition(RectangleEdge.RIGHT);

        // Crear el ChartPanel y ajustar su tamaño
        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new java.awt.Dimension(1050, 500));

        return panel;
    }

    public JPanel crearGraficoBarrasEdadEstudiantes() {
        EstudianteCRUD estudianteCRUD = new EstudianteCRUD();
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        List<Estudiante> estudiantes = estudianteCRUD.listarEstudiantes();
        Map<Integer, Integer> conteoEdades = new HashMap<>();

        // Contar la cantidad de estudiantes por edad
        for (Estudiante est : estudiantes) {
            conteoEdades.put(est.getEdad(), conteoEdades.getOrDefault(est.getEdad(), 0) + 1);
        }

        // Llenar el dataset con los datos, asignando un nombre de serie diferente a cada edad
        for (Map.Entry<Integer, Integer> entry : conteoEdades.entrySet()) {
            dataset.addValue(entry.getValue(), String.valueOf(entry.getKey()), String.valueOf(entry.getKey())); // Usamos la edad como nombre de serie y de categoría
        }

        // Crear el gráfico de barras
        JFreeChart chart = ChartFactory.createBarChart(
                "Distribución de Edad de Estudiantes",
                "Edad",
                "Cantidad",
                dataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        // Ajustar espaciado y ancho de barras
        CategoryPlot plot = chart.getCategoryPlot();
        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setItemMargin(0.1);
        renderer.setMaximumBarWidth(0.1);

        // Asignar colores aleatorios a las barras sin repetir
        List<Color> colors = new ArrayList<>(Arrays.asList(Color.RED, Color.GREEN, Color.BLUE, Color.ORANGE, Color.PINK, Color.YELLOW, Color.CYAN));
        Collections.shuffle(colors);

        // Asignar colores a las barras (se usa setSeriesPaint)
        int seriesIndex = 0;
        for (Integer edad : conteoEdades.keySet()) {
            renderer.setSeriesPaint(seriesIndex, colors.get(seriesIndex % colors.size()));
            seriesIndex++;
        }

        // Ajustar márgenes para evitar corte
        plot.setInsets(new RectangleInsets(10.0, 10.0, 10.0, 10.0));

        // Mostrar las etiquetas de cantidad sobre las barras
        renderer.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator());
        renderer.setBaseItemLabelsVisible(true);
        renderer.setBasePositiveItemLabelPosition(new ItemLabelPosition(ItemLabelAnchor.OUTSIDE12, TextAnchor.BASELINE_CENTER));

        // Asegurarse de que la leyenda se muestra correctamente
        chart.getLegend().setPosition(RectangleEdge.RIGHT);

        // Crear el ChartPanel y ajustar su tamaño
        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new java.awt.Dimension(1050, 500));

        return panel;
    }

    public JPanel crearGraficoBarrasNivelEducativoEstudiantes() {
        EstudianteCRUD estudianteCRUD = new EstudianteCRUD();
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        List<Estudiante> estudiantes = estudianteCRUD.listarEstudiantes();
        Map<NivelEducativoEstu, Integer> conteoNivel = new HashMap<>();

        // Contar la cantidad de estudiantes por nivel educativo
        for (Estudiante est : estudiantes) {
            conteoNivel.put(est.getNivelEducativo(), conteoNivel.getOrDefault(est.getNivelEducativo(), 0) + 1);
        }

        // Llenar el dataset con los datos, asignando un nombre de serie diferente a cada nivel
        for (Map.Entry<NivelEducativoEstu, Integer> entry : conteoNivel.entrySet()) {
            dataset.addValue(entry.getValue(), entry.getKey().toString(), entry.getKey().toString()); // Usamos el nivel educativo como nombre de serie y de categoría
        }

        // Crear el gráfico de barras
        JFreeChart chart = ChartFactory.createBarChart(
                "Distribución de Nivel Educativo de Estudiantes",
                "Nivel Educativo",
                "Cantidad",
                dataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        // Ajustar espaciado y ancho de barras
        CategoryPlot plot = chart.getCategoryPlot();
        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setItemMargin(0.1);
        renderer.setMaximumBarWidth(0.1);

        // Colores personalizados para las barras (asignar un color específico a cada nivel)
        renderer.setSeriesPaint(0, Color.RED);   // Primer nivel (Educación Inicial)
        renderer.setSeriesPaint(1, Color.BLUE);  // Segundo nivel (Educación General Básica)
        renderer.setSeriesPaint(2, Color.GREEN); // Tercer nivel (Bachillerato)

        // Ajustar márgenes para evitar corte
        plot.setInsets(new RectangleInsets(10.0, 10.0, 10.0, 10.0));

        // Mostrar las etiquetas de cantidad sobre las barras
        renderer.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator());
        renderer.setBaseItemLabelsVisible(true);
        renderer.setBasePositiveItemLabelPosition(new ItemLabelPosition(ItemLabelAnchor.OUTSIDE12, TextAnchor.BASELINE_CENTER));

        // Asegurarse de que la leyenda se muestra correctamente
        chart.getLegend().setPosition(RectangleEdge.RIGHT);

        // Crear el ChartPanel y ajustar su tamaño
        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new java.awt.Dimension(1050, 500));

        return panel;
    }

    public JPanel crearGraficoBarrasEstadoTutoria() {
        TutoriaCRUD tutoriaCRUD = new TutoriaCRUD();
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        List<Tutoria> tutorias = tutoriaCRUD.listarTutorias();
        Map<String, Integer> conteoEstado = new HashMap<>();

        // Contar la cantidad de tutorías por estado
        for (Tutoria tutoria : tutorias) {
            conteoEstado.put(tutoria.getEstado(), conteoEstado.getOrDefault(tutoria.getEstado(), 0) + 1);
        }

        // Llenar el dataset con los datos, asignando un nombre de serie diferente a cada estado
        for (Map.Entry<String, Integer> entry : conteoEstado.entrySet()) {
            dataset.addValue(entry.getValue(), entry.getKey(), entry.getKey()); // Usamos el estado como nombre de serie y de categoría
        }

        // Crear el gráfico de barras
        JFreeChart chart = ChartFactory.createBarChart(
                "Distribución de Estado de Tutoría",
                "Estado de Tutoría",
                "Cantidad",
                dataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        // Ajustar espaciado y ancho de barras
        CategoryPlot plot = chart.getCategoryPlot();
        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setItemMargin(0.1);
        renderer.setMaximumBarWidth(0.1);

        // Colores personalizados para las barras
        renderer.setSeriesPaint(0, Color.YELLOW);   // Pendiente
        renderer.setSeriesPaint(1, Color.GREEN);    // Acetada
        renderer.setSeriesPaint(2, Color.RED);      // Rechazada
        renderer.setSeriesPaint(3, Color.BLUE);     // Finalizada

        // Ajustar márgenes para evitar corte
        plot.setInsets(new RectangleInsets(10.0, 10.0, 10.0, 10.0));

        // Mostrar las etiquetas de cantidad sobre las barras
        renderer.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator());
        renderer.setBaseItemLabelsVisible(true);
        renderer.setBasePositiveItemLabelPosition(new ItemLabelPosition(ItemLabelAnchor.OUTSIDE12, TextAnchor.BASELINE_CENTER));

        // Asegurarse de que la leyenda se muestra correctamente
        chart.getLegend().setPosition(RectangleEdge.RIGHT);

        // Crear el ChartPanel y ajustar su tamaño
        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new java.awt.Dimension(1050, 500));

        return panel;
    }

    /* public JPanel crearGraficoLineasSexoEstudiantes() {
        XYSeries series = new XYSeries("Estudiantes");
        EstudianteCRUD estudianteCRUD = new EstudianteCRUD();
        List<Estudiante> estudiantes = estudianteCRUD.listarEstudiantes();
        Map<String, Integer> conteoSexo = new HashMap<>();

        for (Estudiante est : estudiantes) {
            conteoSexo.put(est.getSexo(), conteoSexo.getOrDefault(est.getSexo(), 0) + 1);
        }

        int index = 1;
        for (Map.Entry<String, Integer> entry : conteoSexo.entrySet()) {
            series.add(index++, entry.getValue());
        }

        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(series);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Distribución de Sexo de Estudiantes", "Sexo", "Cantidad",
                dataset);
        // Para gráficos de líneas (usar XYPlot)
        XYPlot plot = chart.getXYPlot();
        NumberAxis yAxis = (NumberAxis) plot.getRangeAxis();
        yAxis.setAutoRangeIncludesZero(false);

        XYLineAndShapeRenderer renderer = (XYLineAndShapeRenderer) plot.getRenderer();
        renderer.setSeriesStroke(0, new BasicStroke(2.0f));
        renderer.setSeriesPaint(0, Color.BLUE);

        // Ajustar márgenes para evitar corte
        plot.setInsets(new RectangleInsets(10.0, 10.0, 10.0, 10.0));

        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new java.awt.Dimension(560, 390)); // Ajusta el tamaño
        return panel;

    }

    // Método para generar gráfico de líneas para nivel educativo de estudiantes
    public JPanel crearGraficoLineasNivelEducativoEstudiantes() {
        XYSeries series = new XYSeries("Estudiantes");
        EstudianteCRUD estudianteCRUD = new EstudianteCRUD();
        List<Estudiante> estudiantes = estudianteCRUD.listarEstudiantes();
        Map<NivelEducativoEstu, Integer> conteoNivel = new HashMap<>();

        for (Estudiante est : estudiantes) {
            conteoNivel.put(est.getNivelEducativo(), conteoNivel.getOrDefault(est.getNivelEducativo(), 0) + 1);
        }

        int index = 1;
        for (Map.Entry<NivelEducativoEstu, Integer> entry : conteoNivel.entrySet()) {
            series.add(index++, entry.getValue());
        }

        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(series);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Distribución de Nivel Educativo de Estudiantes", "Niveles", "Cantidad",
                dataset);
        // Para gráficos de líneas (usar XYPlot)
        XYPlot plot = chart.getXYPlot();
        NumberAxis yAxis = (NumberAxis) plot.getRangeAxis();
        yAxis.setAutoRangeIncludesZero(false);

        XYLineAndShapeRenderer renderer = (XYLineAndShapeRenderer) plot.getRenderer();
        renderer.setSeriesStroke(0, new BasicStroke(2.0f));
        renderer.setSeriesPaint(0, Color.BLUE);
        // Ajustar márgenes para evitar corte
        plot.setInsets(new RectangleInsets(10.0, 10.0, 10.0, 10.0));

        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new java.awt.Dimension(560, 390)); // Ajusta el tamaño
        return panel;

    }
     public JPanel crearGraficoLineasEdadEstudiantes() {
        XYSeries series = new XYSeries("Estudiantes");
        EstudianteCRUD estudianteCRUD = new EstudianteCRUD();
        List<Estudiante> estudiantes = estudianteCRUD.listarEstudiantes();
        Map<Integer, Integer> conteoEdades = new HashMap<>();

        for (Estudiante est : estudiantes) {
            conteoEdades.put(est.getEdad(), conteoEdades.getOrDefault(est.getEdad(), 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : conteoEdades.entrySet()) {
            series.add(entry.getKey(), entry.getValue()); // Usa la edad como el eje X
        }

        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(series);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Distribución de Edad de Estudiantes", "Edad", "Cantidad",
                dataset);
        // Para gráficos de líneas (usar XYPlot)
        XYPlot plot = chart.getXYPlot();
        NumberAxis yAxis = (NumberAxis) plot.getRangeAxis();
        yAxis.setAutoRangeIncludesZero(false);

        XYLineAndShapeRenderer renderer = (XYLineAndShapeRenderer) plot.getRenderer();
        renderer.setSeriesStroke(0, new BasicStroke(2.0f));
        renderer.setSeriesPaint(0, Color.BLUE);
        // Ajustar márgenes para evitar corte
        plot.setInsets(new RectangleInsets(10.0, 10.0, 10.0, 10.0));
        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new java.awt.Dimension(560, 390)); // Ajusta el tamaño
        return panel;
    }*/
    public JPanel crearGraficoPastelDistribucionUsuarios() {
    EstudianteCRUD estudianteCRUD = new EstudianteCRUD();
    TutoresCRUD tutorCRUD = new TutoresCRUD();
    DefaultPieDataset dataset = new DefaultPieDataset();
    
    // Obtener la cantidad de estudiantes y tutores
    int cantidadEstudiantes = estudianteCRUD.listarEstudiantes().size();
    int cantidadTutores = tutorCRUD.listarTutores().size();
    
    // Llenar el dataset con los datos recopilados
    dataset.setValue("Estudiantes", cantidadEstudiantes);
    dataset.setValue("Tutores", cantidadTutores);
    
    // Crear el gráfico de pastel
    JFreeChart chart = ChartFactory.createPieChart(
            "Distribución de Usuarios",
            dataset,
            true, // Mostrar leyenda
            true, // Usar tooltips
            false // No usar URLs
    );
    
    // Personalizar el gráfico
    PiePlot plot = (PiePlot) chart.getPlot();
    plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0}: {1} ({2}%)"));
    plot.setInsets(new RectangleInsets(10.0, 10.0, 10.0, 10.0));
    
    // Asignar colores fijos a las secciones
    plot.setSectionPaint("Estudiantes", Color.BLUE);
    plot.setSectionPaint("Tutores", Color.ORANGE);
    
    // Ajustar el tamaño del gráfico
    ChartPanel panel = new ChartPanel(chart);
    panel.setPreferredSize(new java.awt.Dimension(1050, 500));
    
    return panel;
}
}
