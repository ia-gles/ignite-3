# ClusterMetricApi

All URIs are relative to *http://localhost:10300*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**disableClusterMetric**](ClusterMetricApi.md#disableClusterMetric) | **POST** /management/v1/metric/cluster/disable | Disable metric source |
| [**enableClusterMetric**](ClusterMetricApi.md#enableClusterMetric) | **POST** /management/v1/metric/cluster/enable | Enable metric source |
| [**listClusterMetricSources**](ClusterMetricApi.md#listClusterMetricSources) | **GET** /management/v1/metric/cluster/source | List metric sources |


<a id="disableClusterMetric"></a>
# **disableClusterMetric**
> disableClusterMetric(body)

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
import org.apache.ignite.rest.client.api.ClusterMetricApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    ClusterMetricApi apiInstance = new ClusterMetricApi(defaultClient);
    String body = "body_example"; // String | 
    try {
      apiInstance.disableClusterMetric(body);
    } catch (ApiException e) {
      System.err.println("Exception when calling ClusterMetricApi#disableClusterMetric");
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

<a id="enableClusterMetric"></a>
# **enableClusterMetric**
> enableClusterMetric(body)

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
import org.apache.ignite.rest.client.api.ClusterMetricApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    ClusterMetricApi apiInstance = new ClusterMetricApi(defaultClient);
    String body = "body_example"; // String | 
    try {
      apiInstance.enableClusterMetric(body);
    } catch (ApiException e) {
      System.err.println("Exception when calling ClusterMetricApi#enableClusterMetric");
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

<a id="listClusterMetricSources"></a>
# **listClusterMetricSources**
> List&lt;NodeMetricSources&gt; listClusterMetricSources()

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
import org.apache.ignite.rest.client.api.ClusterMetricApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    ClusterMetricApi apiInstance = new ClusterMetricApi(defaultClient);
    try {
      List<NodeMetricSources> result = apiInstance.listClusterMetricSources();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ClusterMetricApi#listClusterMetricSources");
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

[**List&lt;NodeMetricSources&gt;**](NodeMetricSources.md)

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

