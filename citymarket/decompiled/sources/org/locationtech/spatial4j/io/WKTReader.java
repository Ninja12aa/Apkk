package org.locationtech.spatial4j.io;

import java.io.Reader;
import java.text.ParseException;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.context.SpatialContextFactory;
import org.locationtech.spatial4j.exception.InvalidShapeException;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.ShapeFactory;

/* loaded from: classes3.dex */
public class WKTReader implements ShapeReader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected final SpatialContext ctx;
    protected final ShapeFactory shapeFactory;

    public class State {
        public String dimension;
        public int offset;
        public String rawString;

        public State(String str) {
            this.rawString = str;
        }

        public final boolean eof() {
            return this.offset >= this.rawString.length();
        }

        public SpatialContext getCtx() {
            return WKTReader.this.ctx;
        }

        public WKTReader getParser() {
            return WKTReader.this;
        }

        public double nextDouble() {
            int i10 = this.offset;
            skipDouble();
            int i11 = this.offset;
            if (i10 == i11) {
                throw new ParseException("Expected a number", this.offset);
            }
            try {
                double parseDouble = Double.parseDouble(this.rawString.substring(i10, i11));
                nextIfWhitespace();
                return parseDouble;
            } catch (Exception e10) {
                throw new ParseException(e10.toString(), this.offset);
            }
        }

        public void nextExpect(char c10) {
            if (eof()) {
                throw new ParseException("Expected [" + c10 + "] found EOF", this.offset);
            }
            char charAt = this.rawString.charAt(this.offset);
            if (charAt == c10) {
                this.offset++;
                nextIfWhitespace();
                return;
            }
            throw new ParseException("Expected [" + c10 + "] found [" + charAt + "]", this.offset);
        }

        public boolean nextIf(char c10) {
            if (eof() || this.rawString.charAt(this.offset) != c10) {
                return false;
            }
            this.offset++;
            nextIfWhitespace();
            return true;
        }

        public boolean nextIfEmptyAndSkipZM() {
            char charAt;
            char charAt2;
            if (!eof() && (charAt = this.rawString.charAt(this.offset)) != '(' && Character.isJavaIdentifierPart(charAt)) {
                String nextWord = nextWord();
                if (nextWord.equalsIgnoreCase("EMPTY")) {
                    return true;
                }
                this.dimension = nextWord;
                if (!eof() && (charAt2 = this.rawString.charAt(this.offset)) != '(' && Character.isJavaIdentifierPart(charAt2)) {
                    String nextWord2 = nextWord();
                    if (nextWord2.equalsIgnoreCase("EMPTY")) {
                        return true;
                    }
                    throw new ParseException("Expected EMPTY because found dimension; but got [" + nextWord2 + "]", this.offset);
                }
            }
            return false;
        }

        public void nextIfWhitespace() {
            while (this.offset < this.rawString.length() && Character.isWhitespace(this.rawString.charAt(this.offset))) {
                this.offset++;
            }
        }

        public String nextSubShapeString() {
            int i10 = this.offset;
            int i11 = 0;
            while (this.offset < this.rawString.length()) {
                char charAt = this.rawString.charAt(this.offset);
                if (charAt != ',') {
                    if (charAt == ')') {
                        if (i11 == 0) {
                            break;
                        }
                        i11--;
                    } else if (charAt == '(') {
                        i11++;
                    }
                    this.offset++;
                } else {
                    if (i11 == 0) {
                        break;
                    }
                    this.offset++;
                }
            }
            if (i11 == 0) {
                return this.rawString.substring(i10, this.offset);
            }
            throw new ParseException("Unbalanced parenthesis", i10);
        }

        public String nextWord() {
            int i10 = this.offset;
            while (this.offset < this.rawString.length() && Character.isJavaIdentifierPart(this.rawString.charAt(this.offset))) {
                this.offset++;
            }
            int i11 = this.offset;
            if (i10 == i11) {
                throw new ParseException("Word expected", i10);
            }
            String substring = this.rawString.substring(i10, i11);
            nextIfWhitespace();
            return substring;
        }

        public void skipDouble() {
            int i10 = this.offset;
            while (this.offset < this.rawString.length()) {
                char charAt = this.rawString.charAt(this.offset);
                if (!Character.isDigit(charAt) && charAt != '.' && charAt != '-' && charAt != '+') {
                    if (this.offset == i10) {
                        return;
                    }
                    if (charAt != 'e' && charAt != 'E') {
                        return;
                    }
                }
                this.offset++;
            }
        }

        public void skipNextDoubles() {
            while (!eof()) {
                int i10 = this.offset;
                skipDouble();
                if (i10 == this.offset) {
                    return;
                } else {
                    nextIfWhitespace();
                }
            }
        }
    }

    public WKTReader(SpatialContext spatialContext, SpatialContextFactory spatialContextFactory) {
        this.ctx = spatialContext;
        this.shapeFactory = spatialContext.getShapeFactory();
    }

    static String readString(Reader reader) {
        char[] cArr = new char[1024];
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int read = reader.read(cArr, 0, 1024);
            if (read == -1) {
                return sb2.toString();
            }
            sb2.append(cArr, 0, read);
        }
    }

    @Override // org.locationtech.spatial4j.io.ShapeIO
    public String getFormatName() {
        return ShapeIO.WKT;
    }

    protected State newState(String str) {
        return new State(str);
    }

    public Shape parse(String str) {
        Shape parseIfSupported = parseIfSupported(str);
        if (parseIfSupported != null) {
            return parseIfSupported;
        }
        if (str.length() > 128) {
            str = str.substring(0, 125) + "...";
        }
        throw new ParseException("Unknown Shape definition [" + str + "]", 0);
    }

    protected Shape parseBufferShape(State state) {
        state.nextExpect(PolyshapeWriter.KEY_ARG_START);
        Shape shape = shape(state);
        state.nextExpect(',');
        double normDist = this.shapeFactory.normDist(state.nextDouble());
        state.nextExpect(PolyshapeWriter.KEY_ARG_END);
        return shape.getBuffered(normDist, this.ctx);
    }

    protected Shape parseEnvelopeShape(State state) {
        state.nextExpect(PolyshapeWriter.KEY_ARG_START);
        double nextDouble = state.nextDouble();
        state.nextExpect(',');
        double nextDouble2 = state.nextDouble();
        state.nextExpect(',');
        double nextDouble3 = state.nextDouble();
        state.nextExpect(',');
        double nextDouble4 = state.nextDouble();
        state.nextExpect(PolyshapeWriter.KEY_ARG_END);
        ShapeFactory shapeFactory = this.shapeFactory;
        return shapeFactory.rect(shapeFactory.normX(nextDouble), this.shapeFactory.normX(nextDouble2), this.shapeFactory.normY(nextDouble4), this.shapeFactory.normY(nextDouble3));
    }

    protected Shape parseGeometryCollectionShape(State state) {
        ShapeFactory.MultiShapeBuilder multiShape = this.shapeFactory.multiShape(Shape.class);
        if (state.nextIfEmptyAndSkipZM()) {
            return multiShape.build();
        }
        state.nextExpect(PolyshapeWriter.KEY_ARG_START);
        do {
            multiShape.add(shape(state));
        } while (state.nextIf(','));
        state.nextExpect(PolyshapeWriter.KEY_ARG_END);
        return multiShape.build();
    }

    public Shape parseIfSupported(String str) {
        State newState = newState(str);
        newState.nextIfWhitespace();
        if (newState.eof() || !Character.isLetter(newState.rawString.charAt(newState.offset))) {
            return null;
        }
        try {
            Shape parseShapeByType = parseShapeByType(newState, newState.nextWord());
            if (parseShapeByType == null || newState.eof()) {
                return parseShapeByType;
            }
            throw new ParseException("end of shape expected", newState.offset);
        } catch (IllegalArgumentException e10) {
            throw new InvalidShapeException(e10.getMessage(), e10);
        } catch (ParseException e11) {
            throw e11;
        } catch (InvalidShapeException e12) {
            throw e12;
        } catch (Exception e13) {
            ParseException parseException = new ParseException(e13.toString(), newState.offset);
            parseException.initCause(e13);
            throw parseException;
        }
    }

    protected Shape parseLineStringShape(State state) {
        ShapeFactory.LineStringBuilder lineString = this.shapeFactory.lineString();
        return state.nextIfEmptyAndSkipZM() ? lineString.build() : ((ShapeFactory.LineStringBuilder) pointList(state, lineString)).build();
    }

    protected Shape parseMulitPolygonShape(State state) {
        ShapeFactory.MultiPolygonBuilder multiPolygon = this.shapeFactory.multiPolygon();
        if (!state.nextIfEmptyAndSkipZM()) {
            state.nextExpect(PolyshapeWriter.KEY_ARG_START);
            do {
                multiPolygon.add(polygon(state, multiPolygon.polygon()));
            } while (state.nextIf(','));
            state.nextExpect(PolyshapeWriter.KEY_ARG_END);
        }
        return multiPolygon.build();
    }

    protected Shape parseMultiLineStringShape(State state) {
        ShapeFactory.MultiLineStringBuilder multiLineString = this.shapeFactory.multiLineString();
        if (!state.nextIfEmptyAndSkipZM()) {
            state.nextExpect(PolyshapeWriter.KEY_ARG_START);
            do {
                multiLineString.add((ShapeFactory.LineStringBuilder) pointList(state, multiLineString.lineString()));
            } while (state.nextIf(','));
            state.nextExpect(PolyshapeWriter.KEY_ARG_END);
        }
        return multiLineString.build();
    }

    protected Shape parseMultiPointShape(State state) {
        ShapeFactory.MultiPointBuilder multiPoint = this.shapeFactory.multiPoint();
        if (state.nextIfEmptyAndSkipZM()) {
            return multiPoint.build();
        }
        state.nextExpect(PolyshapeWriter.KEY_ARG_START);
        do {
            boolean nextIf = state.nextIf(PolyshapeWriter.KEY_ARG_START);
            point(state, multiPoint);
            if (nextIf) {
                state.nextExpect(PolyshapeWriter.KEY_ARG_END);
            }
        } while (state.nextIf(','));
        state.nextExpect(PolyshapeWriter.KEY_ARG_END);
        return multiPoint.build();
    }

    protected Shape parsePointShape(State state) {
        if (state.nextIfEmptyAndSkipZM()) {
            return this.shapeFactory.pointXY(Double.NaN, Double.NaN);
        }
        state.nextExpect(PolyshapeWriter.KEY_ARG_START);
        OnePointsBuilder onePointsBuilder = new OnePointsBuilder(this.shapeFactory);
        point(state, onePointsBuilder);
        state.nextExpect(PolyshapeWriter.KEY_ARG_END);
        return onePointsBuilder.getPoint();
    }

    protected Shape parsePolygonShape(State state) {
        ShapeFactory.PolygonBuilder polygon = this.shapeFactory.polygon();
        if (!state.nextIfEmptyAndSkipZM()) {
            polygon = polygon(state, polygon);
        }
        return polygon.buildOrRect();
    }

    protected Shape parseShapeByType(State state, String str) {
        if (str.equalsIgnoreCase("POINT")) {
            return parsePointShape(state);
        }
        if (str.equalsIgnoreCase("MULTIPOINT")) {
            return parseMultiPointShape(state);
        }
        if (str.equalsIgnoreCase("ENVELOPE")) {
            return parseEnvelopeShape(state);
        }
        if (str.equalsIgnoreCase("LINESTRING")) {
            return parseLineStringShape(state);
        }
        if (str.equalsIgnoreCase("POLYGON")) {
            return parsePolygonShape(state);
        }
        if (str.equalsIgnoreCase("GEOMETRYCOLLECTION")) {
            return parseGeometryCollectionShape(state);
        }
        if (str.equalsIgnoreCase("MULTILINESTRING")) {
            return parseMultiLineStringShape(state);
        }
        if (str.equalsIgnoreCase("MULTIPOLYGON")) {
            return parseMulitPolygonShape(state);
        }
        if (str.equalsIgnoreCase("BUFFER")) {
            return parseBufferShape(state);
        }
        return null;
    }

    protected ShapeFactory.PointsBuilder point(State state, ShapeFactory.PointsBuilder pointsBuilder) {
        double nextDouble = state.nextDouble();
        double nextDouble2 = state.nextDouble();
        state.skipNextDoubles();
        pointsBuilder.pointXY(this.shapeFactory.normX(nextDouble), this.shapeFactory.normY(nextDouble2));
        return pointsBuilder;
    }

    protected <B extends ShapeFactory.PointsBuilder> B pointList(State state, B b10) {
        state.nextExpect(PolyshapeWriter.KEY_ARG_START);
        do {
            point(state, b10);
        } while (state.nextIf(','));
        state.nextExpect(PolyshapeWriter.KEY_ARG_END);
        return b10;
    }

    protected ShapeFactory.PolygonBuilder polygon(State state, ShapeFactory.PolygonBuilder polygonBuilder) {
        state.nextExpect(PolyshapeWriter.KEY_ARG_START);
        pointList(state, polygonBuilder);
        while (state.nextIf(',')) {
            ShapeFactory.PolygonBuilder.HoleBuilder hole = polygonBuilder.hole();
            pointList(state, hole);
            hole.endHole();
        }
        state.nextExpect(PolyshapeWriter.KEY_ARG_END);
        return polygonBuilder;
    }

    @Override // org.locationtech.spatial4j.io.ShapeReader
    public Shape read(Reader reader) {
        return parse(readString(reader));
    }

    @Override // org.locationtech.spatial4j.io.ShapeReader
    public Shape readIfSupported(Object obj) {
        try {
            return parseIfSupported(obj.toString());
        } catch (ParseException unused) {
            return null;
        }
    }

    protected Shape shape(State state) {
        String nextWord = state.nextWord();
        Shape parseShapeByType = parseShapeByType(state, nextWord);
        if (parseShapeByType != null) {
            return parseShapeByType;
        }
        throw new ParseException("Shape of type " + nextWord + " is unknown", state.offset);
    }

    @Override // org.locationtech.spatial4j.io.ShapeReader
    public Shape read(Object obj) {
        return parse(obj.toString());
    }
}
