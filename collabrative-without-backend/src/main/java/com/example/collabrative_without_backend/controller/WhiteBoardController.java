package com.example.collabrative_without_backend.controller;


import com.example.collabrative_without_backend.model.Comment;
import com.example.collabrative_without_backend.model.Reaction;
import com.example.collabrative_without_backend.model.Stroke;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;


@Controller
public class WhiteBoardController {


    @MessageMapping("/draw")
    @SendTo("/topic/drawings")
    public Stroke broadcastStroke(Stroke stroke)
    {
        return stroke;
    }

    @MessageMapping("/comment")
    @SendTo("/topic/comments")
    public Comment broadCastComment(Comment comment)
    {
        return comment;
    }

    @MessageMapping("/reaction")
    @SendTo("/topic/reactions")
    public Reaction broadcastReaction(Reaction reaction)
    {
        return reaction;
    }

    @MessageMapping("/erase")
    @SendTo("/topic/erase")
    public String broadcastErase(String  message)
    {
        return "ERASE";
    }
}
