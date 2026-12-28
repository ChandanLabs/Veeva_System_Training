package org.selfpractice.demo.practicestest01.DesingnPatterns.Builder;

public class HttpRequest {

    private String url;
    private String method;

    private String headers;
    private String body;
    private double timeOutSeconds = 30;

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getHeaders() {
        return headers;
    }

    public void setHeaders(String headers) {
        this.headers = headers;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public double getTimeOutSeconds() {
        return timeOutSeconds;
    }

    public void setTimeOutSeconds(double timeOutSeconds) {
        this.timeOutSeconds = timeOutSeconds;
    }

    HttpRequest(HttpRequestBuilder requestBuilder) {
        this.url = requestBuilder.url;
        this.method = requestBuilder.method;
        this.headers = requestBuilder.headers;
        this.body = requestBuilder.body;
        this.timeOutSeconds = requestBuilder.timeOutSeconds;
    }

    static class HttpRequestBuilder {
        private String url;
        private String method;

        private String headers;
        private String body;
        private double timeOutSeconds = 30;


        public HttpRequestBuilder(String url, String method) {
            this.url = url;
            this.method = method;
        }

        public HttpRequestBuilder setHeaders(String headers) {
            this.headers = headers;
            return this;
        }

        public HttpRequestBuilder setBody(String body) {
            this.body = body;
            return this;
        }

        public HttpRequestBuilder setTimeOutSeconds(double time) {
            this.timeOutSeconds = time;
            return this;
        }

        public HttpRequest build() {
            return new HttpRequest(this);
        }

    }

    @Override
    public String toString() {
        return "[URL = "+url + "Method" + method + "Headers"+headers + "Body" + body + "TimeOutsSeconds]" +timeOutSeconds;
    }

}
