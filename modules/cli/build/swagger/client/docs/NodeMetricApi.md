# NodeMetricApi

All URIs are relative to *http://localhost:10300*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**disableNodeMetric**](NodeMetricApi.md#disableNodeMetric) | **POST** /management/v1/metric/node/disable | Disable metric source |
| [**enableNodeMetric**](NodeMetricApi.md#enableNodeMetric) | **POST** /management/v1/metric/node/enable | Enable metric source |
| [**listNodeMetricSets**](NodeMetricApi.md#listNodeMetricSets) | **GET** /management/v1/metric/node/set | List metric sets |
| [**listNodeMetricSources**](NodeMetricApi.md#listNodeMetricSources) | **GET** /management/v1/metric/node/source | List metric sources |


<a id="disableNodeMetric"></a>
# **disableNodeMetric**
> disableNodeMetric(body)

Disable metric source

Disables the specified metric source.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.NodeMetricApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    NodeMetricApi apiInstance = new NodeMetricApi(defaultClient);
    String body = "body_example"; // String | 
    try {
      apiInstance.disableNodeMetric(body);
    } catch (ApiException e) {
      System.err.println("Exception when calling NodeMetricApi#disableNodeMetric");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **body** | **String**|  | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: text/plain
 - **Accept**: application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Metric source disabled. |  -  |
| **500** | Internal error. |  -  |
| **404** | Metric source not found. |  -  |

<a id="enableNodeMetric"></a>
# **enableNodeMetric**
> enableNodeMetric(body)

Enable metric source

Enables the specified metric source.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.NodeMetricApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    NodeMetricApi apiInstance = new NodeMetricApi(defaultClient);
    String body = "body_example"; // String | 
    try {
      apiInstance.enableNodeMetric(body);
    } catch (ApiException e) {
      System.err.println("Exception when calling NodeMetricApi#enableNodeMetric");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **body** | **String**|  | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: text/plain
 - **Accept**: application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Metric source enabled. |  -  |
| **500** | Internal error. |  -  |
| **404** | Metric source not found. |  -  |

<a id="listNodeMetricSets"></a>
# **listNodeMetricSets**
> List&lt;MetricSet&gt; listNodeMetricSets()

List metric sets

Gets a list of all enabled metric sets.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.NodeMetricApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    NodeMetricApi apiInstance = new NodeMetricApi(defaultClient);
    try {
      List<MetricSet> result = apiInstance.listNodeMetricSets();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling NodeMetricApi#listNodeMetricSets");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**List&lt;MetricSet&gt;**](MetricSet.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returned a list of metric sets. |  -  |
| **500** | Internal error |  -  |

<a id="listNodeMetricSources"></a>
# **listNodeMetricSources**
> List&lt;MetricSource&gt; listNodeMetricSources()

List metric sources

Gets a list of all available metric sources.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.NodeMetricApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    NodeMetricApi apiInstance = new NodeMetricApi(defaultClient);
    try {
      List<MetricSource> result = apiInstance.listNodeMetricSources();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling NodeMetricApi#listNodeMetricSources");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**List&lt;MetricSource&gt;**](MetricSource.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returned a list of metric sources. |  -  |
| **500** | Internal error. |  -  |

