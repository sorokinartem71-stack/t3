package ru.networkplan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ObjWriterTest {

    @Test
    void testWriteEmptyModel() throws IOException {
        Model model = new Model();
        StringWriter sw = new StringWriter();
        new ObjWriter().write(model, sw);
        assertEquals("", sw.toString());
    }

    @Test
    void testWriteOnlyVertices() throws IOException {
        Model model = new Model();
        model.setVertices(List.of(
                new Vertex(1.0, 2.5, -3.0),
                new Vertex(0.0, 0.0, 0.0)
        ));

        StringWriter sw = new StringWriter();
        new ObjWriter().write(model, sw);

        String actual = sw.toString().replace("\r\n", "\n");
        String expected =
                String.format(java.util.Locale.US, "v %.6f %.6f %.6f\n", 1.0, 2.5, -3.0) +
                        String.format(java.util.Locale.US, "v %.6f %.6f %.6f\n", 0.0, 0.0, 0.0);

        assertEquals(expected, actual);
    }

    @Test
    void testLocaleIndependence() throws IOException {
        java.util.Locale.setDefault(new java.util.Locale("ru", "RU"));
        try {
            Model model = new Model();
            model.setVertices(List.of(new Vertex(1.5, 2.5, 3.5)));
            StringWriter sw = new StringWriter();
            new ObjWriter().write(model, sw);
            assertTrue(sw.toString().contains("1.500000"));
            assertFalse(sw.toString().contains("1,500000"));
        } finally {
            java.util.Locale.setDefault(java.util.Locale.US);
        }
    }

    @Test
    void testWriteFullModelWithDifferentFaceFormats() throws IOException {
        Model model = new Model();
        model.setVertices(List.of(
                new Vertex(0, 0, 0),
                new Vertex(1, 0, 0),
                new Vertex(1, 1, 0)
        ));
        model.setTextureVertices(List.of(
                new TextureVertex(0.0, 0.0),
                new TextureVertex(1.0, 0.0),
                new TextureVertex(1.0, 1.0)
        ));
        model.setNormals(List.of(new Normal(0, 0, 1)));

        Face face1 = new Face(List.of(
                new FaceVertex(1, 1, 1),
                new FaceVertex(2, 2, 1),
                new FaceVertex(3, 3, 1)
        ));
        Face face2 = new Face(List.of(
                new FaceVertex(1, null, 1),
                new FaceVertex(2, null, 1),
                new FaceVertex(3, null, 1)
        ));
        model.setFaces(List.of(face1, face2));

        StringWriter sw = new StringWriter();
        new ObjWriter().write(model, sw);
        String result = sw.toString();

        assertTrue(result.contains("f 1/1/1 2/2/1 3/3/1"));
        assertTrue(result.contains("f 1//1 2//1 3//1"));
    }

    @Test
    void testWriteToFile(@TempDir Path tempDir) throws IOException {
        Model model = new Model();
        model.setVertices(List.of(
                new Vertex(1.0, 0.0, 0.0),
                new Vertex(0.0, 1.0, 0.0),
                new Vertex(0.0, 0.0, 1.0)
        ));
        model.setFaces(List.of(new Face(List.of(
                new FaceVertex(1, null, null),
                new FaceVertex(2, null, null),
                new FaceVertex(3, null, null)
        ))));

        Path outFile = tempDir.resolve("model.obj");
        new ObjWriter().write(model, outFile.toString());

        String content = Files.readString(outFile);
        assertTrue(content.contains("v 1.000000 0.000000 0.000000"));
        assertTrue(content.contains("f 1 2 3"));
    }

    @Test
    void testNullModelThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new ObjWriter().write(null, new StringWriter()));
    }

    @Test
    void testNullWriterThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new ObjWriter().write(new Model(), (java.io.Writer) null));
    }

    @Test
    void testBlankPathThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new ObjWriter().write(new Model(), "  "));
    }
}