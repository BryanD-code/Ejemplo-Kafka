package com.bryan.backend.consumer.listeners;

import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class StrConsumerListener {

    @KafkaListener(groupId = "group-1",
            topicPartitions = @TopicPartition(topic = "topic",partitions = {"0"})
            ,containerFactory = "validMessageContainerFactory")
    public void Listener1(String message){
        log.info("LISTNER1 ::: Recibiendo un mensaje {}",message);

    } @KafkaListener(groupId = "group-1",
            topicPartitions = @TopicPartition(topic = "topic",partitions = {"1"})
            ,containerFactory = "validMessageContainerFactory")
    public void Listener2(String message){
        log.info("LISTNER2 ::: Recibiendo un mensaje {}",message);

    } @KafkaListener(groupId = "group-2",topics = "topic",containerFactory = "validMessageContainerFactory")
    public void Listener3(String message){
        log.info("LISTNER3 ::: Recibiendo un mensaje {}",message);

    }


}
