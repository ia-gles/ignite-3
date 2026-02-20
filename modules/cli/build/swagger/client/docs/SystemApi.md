# SystemApi

All URIs are relative to *http://localhost:10300*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**migrate**](SystemApi.md#migrate) | **POST** /management/v1/recovery/cluster/migrate |  |
| [**resetCluster**](SystemApi.md#resetCluster) | **POST** /management/v1/recovery/cluster/reset |  |


<a id="migrate"></a>
# **migrate**
> migrate(migrateRequest)



Migrates nodes from old cluster to new (repaired) cluster.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.SystemApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    SystemApi apiInstance = new SystemApi(defaultClient);
    MigrateRequest migrateRequest = new MigrateRequest(); // MigrateRequest | 
    try {
      apiInstance.migrate(migrateRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling SystemApi#migrate");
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
| **migrateRequest** | [**MigrateRequest**](MigrateRequest.md)|  | |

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
| **200** | Migration initiated. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

<a id="resetCluster"></a>
# **resetCluster**
> resetCluster(resetClusterRequest)



Initiates cluster reset to repair CMG/Metastorage group/both.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.SystemApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    SystemApi apiInstance = new SystemApi(defaultClient);
    ResetClusterRequest resetClusterRequest = new ResetClusterRequest(); // ResetClusterRequest | 
    try {
      apiInstance.resetCluster(resetClusterRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling SystemApi#resetCluster");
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
| **resetClusterRequest** | [**ResetClusterRequest**](ResetClusterRequest.md)|  | |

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
| **200** | Cluster reset initiated. |  -  |
| **500** | Internal error. |  -  |
| **400** | Bad request. |  -  |

