package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.util.JsonParserDelegate;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class FilteringParserDelegate extends JsonParserDelegate {
    protected boolean _allowMultipleMatches;
    protected JsonToken _currToken;
    protected TokenFilterContext _exposedContext;
    protected TokenFilterContext _headContext;

    @Deprecated
    protected boolean _includeImmediateParent;
    protected boolean _includePath;
    protected TokenFilter _itemFilter;
    protected JsonToken _lastClearedToken;
    protected int _matchCount;
    protected TokenFilter rootFilter;

    public FilteringParserDelegate(JsonParser jsonParser, TokenFilter tokenFilter, boolean z10, boolean z11) {
        super(jsonParser);
        this.rootFilter = tokenFilter;
        this._itemFilter = tokenFilter;
        this._headContext = TokenFilterContext.createRootContext(tokenFilter);
        this._includePath = z10;
        this._allowMultipleMatches = z11;
    }

    private JsonToken _nextBuffered(TokenFilterContext tokenFilterContext) {
        this._exposedContext = tokenFilterContext;
        JsonToken nextTokenToRead = tokenFilterContext.nextTokenToRead();
        if (nextTokenToRead != null) {
            return nextTokenToRead;
        }
        while (tokenFilterContext != this._headContext) {
            tokenFilterContext = this._exposedContext.findChildOf(tokenFilterContext);
            this._exposedContext = tokenFilterContext;
            if (tokenFilterContext == null) {
                throw _constructError("Unexpected problem: chain of filtered context broken");
            }
            JsonToken nextTokenToRead2 = tokenFilterContext.nextTokenToRead();
            if (nextTokenToRead2 != null) {
                return nextTokenToRead2;
            }
        }
        throw _constructError("Internal error: failed to locate expected buffered tokens");
    }

    private final boolean _verifyAllowedMatches() {
        int i10 = this._matchCount;
        if (i10 != 0 && !this._allowMultipleMatches) {
            return false;
        }
        this._matchCount = i10 + 1;
        return true;
    }

    protected JsonStreamContext _filterContext() {
        TokenFilterContext tokenFilterContext = this._exposedContext;
        return tokenFilterContext != null ? tokenFilterContext : this._headContext;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0094, code lost:
    
        r1 = r6._headContext.createChildArrayContext(r1, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final JsonToken _nextToken2() {
        JsonToken nextToken;
        TokenFilter checkValue;
        TokenFilter includeProperty;
        JsonToken _nextTokenWithBuffering;
        JsonToken _nextTokenWithBuffering2;
        TokenFilter tokenFilter;
        JsonToken _nextTokenWithBuffering3;
        while (true) {
            nextToken = this.delegate.nextToken();
            if (nextToken != null) {
                int id2 = nextToken.id();
                if (id2 == 1) {
                    tokenFilter = this._itemFilter;
                    TokenFilter tokenFilter2 = TokenFilter.INCLUDE_ALL;
                    if (tokenFilter == tokenFilter2) {
                        break;
                    }
                    if (tokenFilter != null && (tokenFilter = this._headContext.checkValue(tokenFilter)) != null) {
                        if (tokenFilter != tokenFilter2) {
                            tokenFilter = tokenFilter.filterStartObject();
                        }
                        this._itemFilter = tokenFilter;
                        if (tokenFilter == tokenFilter2) {
                            break;
                        }
                        TokenFilterContext createChildObjectContext = this._headContext.createChildObjectContext(tokenFilter, false);
                        this._headContext = createChildObjectContext;
                        if (this._includePath && (_nextTokenWithBuffering3 = _nextTokenWithBuffering(createChildObjectContext)) != null) {
                            this._currToken = _nextTokenWithBuffering3;
                            return _nextTokenWithBuffering3;
                        }
                    }
                    this.delegate.skipChildren();
                } else {
                    if (id2 != 2) {
                        if (id2 == 3) {
                            TokenFilter tokenFilter3 = this._itemFilter;
                            TokenFilter tokenFilter4 = TokenFilter.INCLUDE_ALL;
                            if (tokenFilter3 == tokenFilter4) {
                                break;
                            }
                            if (tokenFilter3 != null && (tokenFilter3 = this._headContext.checkValue(tokenFilter3)) != null) {
                                if (tokenFilter3 != tokenFilter4) {
                                    tokenFilter3 = tokenFilter3.filterStartArray();
                                }
                                this._itemFilter = tokenFilter3;
                                if (tokenFilter3 == tokenFilter4) {
                                    break;
                                }
                                TokenFilterContext createChildArrayContext = this._headContext.createChildArrayContext(tokenFilter3, false);
                                this._headContext = createChildArrayContext;
                                if (this._includePath && (_nextTokenWithBuffering2 = _nextTokenWithBuffering(createChildArrayContext)) != null) {
                                    this._currToken = _nextTokenWithBuffering2;
                                    return _nextTokenWithBuffering2;
                                }
                            }
                            this.delegate.skipChildren();
                        } else if (id2 != 4) {
                            if (id2 != 5) {
                                TokenFilter tokenFilter5 = this._itemFilter;
                                TokenFilter tokenFilter6 = TokenFilter.INCLUDE_ALL;
                                if (tokenFilter5 == tokenFilter6) {
                                    this._currToken = nextToken;
                                    return nextToken;
                                }
                                if (tokenFilter5 != null && ((checkValue = this._headContext.checkValue(tokenFilter5)) == tokenFilter6 || (checkValue != null && checkValue.includeValue(this.delegate)))) {
                                    if (_verifyAllowedMatches()) {
                                        this._currToken = nextToken;
                                        return nextToken;
                                    }
                                }
                            } else {
                                String currentName = this.delegate.getCurrentName();
                                TokenFilter fieldName = this._headContext.setFieldName(currentName);
                                TokenFilter tokenFilter7 = TokenFilter.INCLUDE_ALL;
                                if (fieldName == tokenFilter7) {
                                    this._itemFilter = fieldName;
                                    break;
                                }
                                if (fieldName == null || (includeProperty = fieldName.includeProperty(currentName)) == null) {
                                    this.delegate.nextToken();
                                    this.delegate.skipChildren();
                                } else {
                                    this._itemFilter = includeProperty;
                                    if (includeProperty == tokenFilter7) {
                                        if (_verifyAllowedMatches() && this._includePath) {
                                            this._currToken = nextToken;
                                            return nextToken;
                                        }
                                    } else if (this._includePath && (_nextTokenWithBuffering = _nextTokenWithBuffering(this._headContext)) != null) {
                                        this._currToken = _nextTokenWithBuffering;
                                        return _nextTokenWithBuffering;
                                    }
                                }
                            }
                        }
                    }
                    boolean isStartHandled = this._headContext.isStartHandled();
                    TokenFilter filter = this._headContext.getFilter();
                    if (filter != null && filter != TokenFilter.INCLUDE_ALL) {
                        filter.filterFinishArray();
                    }
                    TokenFilterContext parent = this._headContext.getParent();
                    this._headContext = parent;
                    this._itemFilter = parent.getFilter();
                    if (isStartHandled) {
                        this._currToken = nextToken;
                        return nextToken;
                    }
                }
            } else {
                this._currToken = nextToken;
                return nextToken;
            }
        }
        TokenFilterContext createChildArrayContext2 = this._headContext.createChildObjectContext(tokenFilter, true);
        this._headContext = createChildArrayContext2;
        this._currToken = nextToken;
        return nextToken;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a8, code lost:
    
        r5._headContext = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        return _nextBuffered(r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final JsonToken _nextTokenWithBuffering(TokenFilterContext tokenFilterContext) {
        TokenFilter checkValue;
        TokenFilterContext createChildObjectContext;
        TokenFilterContext createChildObjectContext2;
        TokenFilter checkValue2;
        TokenFilter includeProperty;
        while (true) {
            JsonToken nextToken = this.delegate.nextToken();
            if (nextToken == null) {
                return nextToken;
            }
            int id2 = nextToken.id();
            boolean z10 = false;
            if (id2 != 1) {
                if (id2 != 2) {
                    if (id2 == 3) {
                        TokenFilter checkValue3 = this._headContext.checkValue(this._itemFilter);
                        if (checkValue3 != null) {
                            TokenFilter tokenFilter = TokenFilter.INCLUDE_ALL;
                            if (checkValue3 != tokenFilter) {
                                checkValue3 = checkValue3.filterStartArray();
                            }
                            this._itemFilter = checkValue3;
                            if (checkValue3 == tokenFilter) {
                                createChildObjectContext = this._headContext.createChildArrayContext(checkValue3, true);
                                break;
                            }
                            createChildObjectContext2 = this._headContext.createChildArrayContext(checkValue3, false);
                            this._headContext = createChildObjectContext2;
                        }
                    } else if (id2 != 4) {
                        if (id2 != 5) {
                            TokenFilter tokenFilter2 = this._itemFilter;
                            TokenFilter tokenFilter3 = TokenFilter.INCLUDE_ALL;
                            if (tokenFilter2 == tokenFilter3) {
                                return _nextBuffered(tokenFilterContext);
                            }
                            if (tokenFilter2 != null && ((checkValue2 = this._headContext.checkValue(tokenFilter2)) == tokenFilter3 || (checkValue2 != null && checkValue2.includeValue(this.delegate)))) {
                                if (_verifyAllowedMatches()) {
                                    return _nextBuffered(tokenFilterContext);
                                }
                            }
                        } else {
                            String currentName = this.delegate.getCurrentName();
                            TokenFilter fieldName = this._headContext.setFieldName(currentName);
                            TokenFilter tokenFilter4 = TokenFilter.INCLUDE_ALL;
                            if (fieldName == tokenFilter4) {
                                this._itemFilter = fieldName;
                                break;
                            }
                            if (fieldName == null || (includeProperty = fieldName.includeProperty(currentName)) == null) {
                                this.delegate.nextToken();
                            } else {
                                this._itemFilter = includeProperty;
                                if (includeProperty != tokenFilter4) {
                                    continue;
                                } else {
                                    if (_verifyAllowedMatches()) {
                                        return _nextBuffered(tokenFilterContext);
                                    }
                                    this._itemFilter = this._headContext.setFieldName(currentName);
                                }
                            }
                        }
                    }
                    this.delegate.skipChildren();
                }
                TokenFilter filter = this._headContext.getFilter();
                if (filter != null && filter != TokenFilter.INCLUDE_ALL) {
                    filter.filterFinishArray();
                }
                TokenFilterContext tokenFilterContext2 = this._headContext;
                if (tokenFilterContext2 == tokenFilterContext && tokenFilterContext2.isStartHandled()) {
                    z10 = true;
                }
                TokenFilterContext parent = this._headContext.getParent();
                this._headContext = parent;
                this._itemFilter = parent.getFilter();
                if (z10) {
                    return nextToken;
                }
            } else {
                TokenFilter tokenFilter5 = this._itemFilter;
                TokenFilter tokenFilter6 = TokenFilter.INCLUDE_ALL;
                if (tokenFilter5 == tokenFilter6) {
                    this._headContext = this._headContext.createChildObjectContext(tokenFilter5, true);
                    return nextToken;
                }
                if (tokenFilter5 != null && (checkValue = this._headContext.checkValue(tokenFilter5)) != null) {
                    if (checkValue != tokenFilter6) {
                        checkValue = checkValue.filterStartObject();
                    }
                    this._itemFilter = checkValue;
                    TokenFilterContext tokenFilterContext3 = this._headContext;
                    if (checkValue == tokenFilter6) {
                        createChildObjectContext = tokenFilterContext3.createChildObjectContext(checkValue, true);
                        break;
                    }
                    createChildObjectContext2 = tokenFilterContext3.createChildObjectContext(checkValue, false);
                    this._headContext = createChildObjectContext2;
                }
                this.delegate.skipChildren();
            }
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public void clearCurrentToken() {
        JsonToken jsonToken = this._currToken;
        if (jsonToken != null) {
            this._lastClearedToken = jsonToken;
            this._currToken = null;
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public JsonToken currentToken() {
        return this._currToken;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public final int currentTokenId() {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == null) {
            return 0;
        }
        return jsonToken.id();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public BigInteger getBigIntegerValue() {
        return this.delegate.getBigIntegerValue();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public byte[] getBinaryValue(Base64Variant base64Variant) {
        return this.delegate.getBinaryValue(base64Variant);
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public boolean getBooleanValue() {
        return this.delegate.getBooleanValue();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public byte getByteValue() {
        return this.delegate.getByteValue();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public JsonLocation getCurrentLocation() {
        return this.delegate.getCurrentLocation();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public String getCurrentName() {
        JsonStreamContext _filterContext = _filterContext();
        JsonToken jsonToken = this._currToken;
        if (jsonToken != JsonToken.START_OBJECT && jsonToken != JsonToken.START_ARRAY) {
            return _filterContext.getCurrentName();
        }
        JsonStreamContext parent = _filterContext.getParent();
        if (parent == null) {
            return null;
        }
        return parent.getCurrentName();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public JsonToken getCurrentToken() {
        return this._currToken;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public final int getCurrentTokenId() {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == null) {
            return 0;
        }
        return jsonToken.id();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public BigDecimal getDecimalValue() {
        return this.delegate.getDecimalValue();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public double getDoubleValue() {
        return this.delegate.getDoubleValue();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public Object getEmbeddedObject() {
        return this.delegate.getEmbeddedObject();
    }

    public TokenFilter getFilter() {
        return this.rootFilter;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public float getFloatValue() {
        return this.delegate.getFloatValue();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public int getIntValue() {
        return this.delegate.getIntValue();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public JsonToken getLastClearedToken() {
        return this._lastClearedToken;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public long getLongValue() {
        return this.delegate.getLongValue();
    }

    public int getMatchCount() {
        return this._matchCount;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public JsonParser.NumberType getNumberType() {
        return this.delegate.getNumberType();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public Number getNumberValue() {
        return this.delegate.getNumberValue();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public JsonStreamContext getParsingContext() {
        return _filterContext();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public short getShortValue() {
        return this.delegate.getShortValue();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public String getText() {
        return this.delegate.getText();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public char[] getTextCharacters() {
        return this.delegate.getTextCharacters();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public int getTextLength() {
        return this.delegate.getTextLength();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public int getTextOffset() {
        return this.delegate.getTextOffset();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public JsonLocation getTokenLocation() {
        return this.delegate.getTokenLocation();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public boolean getValueAsBoolean() {
        return this.delegate.getValueAsBoolean();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public double getValueAsDouble() {
        return this.delegate.getValueAsDouble();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public int getValueAsInt() {
        return this.delegate.getValueAsInt();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public long getValueAsLong() {
        return this.delegate.getValueAsLong();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public String getValueAsString() {
        return this.delegate.getValueAsString();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public boolean hasCurrentToken() {
        return this._currToken != null;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public boolean hasTextCharacters() {
        return this.delegate.hasTextCharacters();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public final boolean hasToken(JsonToken jsonToken) {
        return this._currToken == jsonToken;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public boolean hasTokenId(int i10) {
        JsonToken jsonToken = this._currToken;
        return jsonToken == null ? i10 == 0 : jsonToken.id() == i10;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public boolean isExpectedStartArrayToken() {
        return this._currToken == JsonToken.START_ARRAY;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public boolean isExpectedStartObjectToken() {
        return this._currToken == JsonToken.START_OBJECT;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public JsonToken nextToken() {
        JsonToken nextToken;
        JsonToken _nextTokenWithBuffering;
        TokenFilterContext createChildObjectContext;
        JsonToken _nextTokenWithBuffering2;
        TokenFilter includeProperty;
        JsonToken _nextTokenWithBuffering3;
        TokenFilter checkValue;
        JsonToken jsonToken;
        if (!this._allowMultipleMatches && (jsonToken = this._currToken) != null && this._exposedContext == null && jsonToken.isScalarValue() && !this._headContext.isStartHandled() && !this._includePath && this._itemFilter == TokenFilter.INCLUDE_ALL) {
            this._currToken = null;
            return null;
        }
        TokenFilterContext tokenFilterContext = this._exposedContext;
        if (tokenFilterContext != null) {
            do {
                JsonToken nextTokenToRead = tokenFilterContext.nextTokenToRead();
                if (nextTokenToRead != null) {
                    this._currToken = nextTokenToRead;
                    return nextTokenToRead;
                }
                TokenFilterContext tokenFilterContext2 = this._headContext;
                if (tokenFilterContext == tokenFilterContext2) {
                    this._exposedContext = null;
                    if (tokenFilterContext.inArray()) {
                        nextToken = this.delegate.getCurrentToken();
                        this._currToken = nextToken;
                        return nextToken;
                    }
                } else {
                    tokenFilterContext = tokenFilterContext2.findChildOf(tokenFilterContext);
                    this._exposedContext = tokenFilterContext;
                }
            } while (tokenFilterContext != null);
            throw _constructError("Unexpected problem: chain of filtered context broken");
        }
        nextToken = this.delegate.nextToken();
        if (nextToken == null) {
            this._currToken = nextToken;
            return nextToken;
        }
        int id2 = nextToken.id();
        if (id2 == 1) {
            TokenFilter tokenFilter = this._itemFilter;
            TokenFilter tokenFilter2 = TokenFilter.INCLUDE_ALL;
            if (tokenFilter != tokenFilter2) {
                if (tokenFilter != null && (tokenFilter = this._headContext.checkValue(tokenFilter)) != null) {
                    if (tokenFilter != tokenFilter2) {
                        tokenFilter = tokenFilter.filterStartObject();
                    }
                    this._itemFilter = tokenFilter;
                    if (tokenFilter != tokenFilter2) {
                        TokenFilterContext createChildObjectContext2 = this._headContext.createChildObjectContext(tokenFilter, false);
                        this._headContext = createChildObjectContext2;
                        if (this._includePath && (_nextTokenWithBuffering = _nextTokenWithBuffering(createChildObjectContext2)) != null) {
                            this._currToken = _nextTokenWithBuffering;
                            return _nextTokenWithBuffering;
                        }
                        return _nextToken2();
                    }
                }
                this.delegate.skipChildren();
                return _nextToken2();
            }
            createChildObjectContext = this._headContext.createChildObjectContext(tokenFilter, true);
            this._headContext = createChildObjectContext;
            this._currToken = nextToken;
            return nextToken;
        }
        if (id2 != 2) {
            if (id2 == 3) {
                TokenFilter tokenFilter3 = this._itemFilter;
                TokenFilter tokenFilter4 = TokenFilter.INCLUDE_ALL;
                if (tokenFilter3 != tokenFilter4) {
                    if (tokenFilter3 != null && (tokenFilter3 = this._headContext.checkValue(tokenFilter3)) != null) {
                        if (tokenFilter3 != tokenFilter4) {
                            tokenFilter3 = tokenFilter3.filterStartArray();
                        }
                        this._itemFilter = tokenFilter3;
                        if (tokenFilter3 != tokenFilter4) {
                            TokenFilterContext createChildArrayContext = this._headContext.createChildArrayContext(tokenFilter3, false);
                            this._headContext = createChildArrayContext;
                            if (this._includePath && (_nextTokenWithBuffering2 = _nextTokenWithBuffering(createChildArrayContext)) != null) {
                                this._currToken = _nextTokenWithBuffering2;
                                return _nextTokenWithBuffering2;
                            }
                        }
                    }
                    this.delegate.skipChildren();
                }
                createChildObjectContext = this._headContext.createChildArrayContext(tokenFilter3, true);
                this._headContext = createChildObjectContext;
                this._currToken = nextToken;
                return nextToken;
            }
            if (id2 != 4) {
                if (id2 != 5) {
                    TokenFilter tokenFilter5 = this._itemFilter;
                    TokenFilter tokenFilter6 = TokenFilter.INCLUDE_ALL;
                    if (tokenFilter5 == tokenFilter6) {
                        this._currToken = nextToken;
                        return nextToken;
                    }
                    if (tokenFilter5 != null && (((checkValue = this._headContext.checkValue(tokenFilter5)) == tokenFilter6 || (checkValue != null && checkValue.includeValue(this.delegate))) && _verifyAllowedMatches())) {
                        this._currToken = nextToken;
                        return nextToken;
                    }
                } else {
                    String currentName = this.delegate.getCurrentName();
                    TokenFilter fieldName = this._headContext.setFieldName(currentName);
                    TokenFilter tokenFilter7 = TokenFilter.INCLUDE_ALL;
                    if (fieldName == tokenFilter7) {
                        this._itemFilter = fieldName;
                        if (!this._includePath && this._includeImmediateParent && !this._headContext.isStartHandled()) {
                            nextToken = this._headContext.nextTokenToRead();
                            this._exposedContext = this._headContext;
                        }
                        this._currToken = nextToken;
                        return nextToken;
                    }
                    if (fieldName == null || (includeProperty = fieldName.includeProperty(currentName)) == null) {
                        this.delegate.nextToken();
                        this.delegate.skipChildren();
                    } else {
                        this._itemFilter = includeProperty;
                        if (includeProperty == tokenFilter7) {
                            if (!_verifyAllowedMatches()) {
                                this.delegate.nextToken();
                                this.delegate.skipChildren();
                            } else if (this._includePath) {
                                this._currToken = nextToken;
                                return nextToken;
                            }
                        }
                        if (this._includePath && (_nextTokenWithBuffering3 = _nextTokenWithBuffering(this._headContext)) != null) {
                            this._currToken = _nextTokenWithBuffering3;
                            return _nextTokenWithBuffering3;
                        }
                    }
                }
            }
            return _nextToken2();
        }
        boolean isStartHandled = this._headContext.isStartHandled();
        TokenFilter filter = this._headContext.getFilter();
        if (filter != null && filter != TokenFilter.INCLUDE_ALL) {
            filter.filterFinishArray();
        }
        TokenFilterContext parent = this._headContext.getParent();
        this._headContext = parent;
        this._itemFilter = parent.getFilter();
        if (isStartHandled) {
            this._currToken = nextToken;
            return nextToken;
        }
        return _nextToken2();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public JsonToken nextValue() {
        JsonToken nextToken = nextToken();
        return nextToken == JsonToken.FIELD_NAME ? nextToken() : nextToken;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public void overrideCurrentName(String str) {
        throw new UnsupportedOperationException("Can not currently override name during filtering read");
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public int readBinaryValue(Base64Variant base64Variant, OutputStream outputStream) {
        return this.delegate.readBinaryValue(base64Variant, outputStream);
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public JsonParser skipChildren() {
        JsonToken jsonToken = this._currToken;
        if (jsonToken != JsonToken.START_OBJECT && jsonToken != JsonToken.START_ARRAY) {
            return this;
        }
        int i10 = 1;
        while (true) {
            JsonToken nextToken = nextToken();
            if (nextToken == null) {
                return this;
            }
            if (nextToken.isStructStart()) {
                i10++;
            } else if (nextToken.isStructEnd() && i10 - 1 == 0) {
                return this;
            }
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public boolean getValueAsBoolean(boolean z10) {
        return this.delegate.getValueAsBoolean(z10);
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public double getValueAsDouble(double d10) {
        return this.delegate.getValueAsDouble(d10);
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public int getValueAsInt(int i10) {
        return this.delegate.getValueAsInt(i10);
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public long getValueAsLong(long j10) {
        return this.delegate.getValueAsLong(j10);
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public String getValueAsString(String str) {
        return this.delegate.getValueAsString(str);
    }
}
