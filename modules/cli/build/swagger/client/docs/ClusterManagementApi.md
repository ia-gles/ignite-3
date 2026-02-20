# ClusterManagementApi

All URIs are relative to *http://localhost:10300*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**clusterState**](ClusterManagementApi.md#clusterState) | **GET** /management/v1/cluster/state | Get cluster state |
| [**init**](ClusterManagementApi.md#init) | **POST** /management/v1/cluster/init | Initialize cluster |


<a id="clusterState"></a>
# **clusterState**
> ClusterState clusterState()

Get cluster state

Returns current cluster status.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.ClusterManagementApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    ClusterManagementApi apiInstance = new ClusterManagementApi(defaultClient);
    try {
      ClusterState result = apiInstance.clusterState();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ClusterManagementApi#clusterState");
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

[**ClusterState**](ClusterState.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Cluster status returned. |  -  |
| **404** | Cluster status not found. Most likely, the cluster is not initialized. |  -  |
| **500** | Internal error. |  -  |

<a id="init"></a>
# **init**
> init(initCommand)

Initialize cluster

Initialize a new cluster.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.ClusterManagementApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    ClusterManagementApi apiInstance = new ClusterManagementApi(defaultClient);
    InitCommand initCommand = new InitCommand(); // InitCommand | 
    try {
      apiInstance.init(initCommand);
    } catch (ApiException e) {
      System.err.println("Exception when calling ClusterManagementApi#init");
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
| **initCommand** | [**InitCommand**](InitCommand.md)|  | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Cluster initialized. |  -  |
| **500** | Internal error. |  -  |
| **400** | Incorrect configuration. |  -  |

