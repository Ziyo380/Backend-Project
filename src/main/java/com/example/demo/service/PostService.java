package com.example.demo.service;

import com.example.demo.entity.PostData;
import com.example.demo.model.Post;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PostService {

    private final RestTemplate restTemplate;

    private final PostDataService postDataService;

    @Value("${api.jsonplaceholder}")
    private String api;

    public PostService(RestTemplate restTemplate, PostDataService postDataService) {
        this.restTemplate = restTemplate;
        this.postDataService = postDataService;
    }
    public Post save(Post post){
        HttpHeaders headers=new HttpHeaders();
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        HttpEntity<Post> entity=new HttpEntity<>(post,headers);
        Post result=restTemplate.postForObject(api+"/posts",entity,Post.class);
        return result;
    }
    public List<Post> findAllByQueryParam(Long postId) {

        HttpEntity<Void> entity = new HttpEntity<>(getHeader());

        String url = UriComponentsBuilder
                .fromHttpUrl(api + "/posts")
                .queryParam("userId", postId) // jsonplaceholder ожидает userId
                .toUriString();

        return restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                List.class
        ).getBody();
    }


    public Object findAll(){
        HttpHeaders headers =new HttpHeaders();
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        HttpEntity<Post[]> entity=new HttpEntity<>(headers);
        Post[] result=restTemplate.exchange(this.api+"/posts", HttpMethod.GET, entity, Post[].class).getBody();
        postDataService.saveAll(result);
        return result;
    }
    private HttpHeaders getHeader(){
        HttpHeaders headers=new HttpHeaders();
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        return headers;
    }
    public Page<PostData> findAll(Pageable pageable){
        return postDataService.findAll(pageable);
    }
}
