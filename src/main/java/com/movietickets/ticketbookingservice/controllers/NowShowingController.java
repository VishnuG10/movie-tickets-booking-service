package com.movietickets.ticketbookingservice.controllers;

import com.movietickets.ticketbookingservice.dtos.ResponseWrapper;
import com.movietickets.ticketbookingservice.exceptions.DuplicateNowShowingException;
import com.movietickets.ticketbookingservice.exceptions.MovieDoesNotExistException;
import com.movietickets.ticketbookingservice.exceptions.NowShowingDoesNotExistException;
import com.movietickets.ticketbookingservice.models.NowShowing;
import com.movietickets.ticketbookingservice.services.NowShowingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nowShowings")
public class NowShowingController {

    @Autowired
    private NowShowingService nowShowingService;

    @PostMapping("/addNowShowing")
    public ResponseEntity<ResponseWrapper<?>> addNowShowing(@RequestBody NowShowing nowShowing) {
        try {
            NowShowing nowShowing1 = nowShowingService.addNowShowing(nowShowing);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(nowShowing));
        } catch (DuplicateNowShowingException e) {
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        } catch (MovieDoesNotExistException e) {
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }
    @GetMapping("/getAllNowShowing")
    public ResponseEntity<ResponseWrapper<?>> getAllNowShowing(){
        try {
            List<NowShowing> nowShowings=nowShowingService.getAllNowShowing();
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(nowShowings));
        }
        catch (NowShowingDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }
    @GetMapping("/getNowShowing")
    public ResponseEntity<ResponseWrapper<?>> getNowShowing(@RequestParam Long movieId, @RequestParam String location, @RequestParam String showTime) {
        try {
            NowShowing nowShowing = nowShowingService.getNowShowing(movieId, location, showTime);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(nowShowing));
        }
        catch (NowShowingDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
        catch (MovieDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }

    @PutMapping("/updateNowShowing")
    public ResponseEntity<ResponseWrapper<?>> updateNowShowing(Long movieId, String location, String showTime, String updatedLocation, String updatedShowTime){
        try {
            NowShowing updatedNowShowing = nowShowingService.updateNowShowing(movieId, location, showTime, updatedLocation, updatedShowTime);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>(updatedNowShowing));
        }
        catch (MovieDoesNotExistException e) {
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                .body(new ResponseWrapper<>(e.getMessage()));
        }
        catch (DuplicateNowShowingException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
        catch (NowShowingDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
    }

    @DeleteMapping("/deleteNowShowing")
    public ResponseEntity<ResponseWrapper<?>> deleteNowShowing(Long movieId, String location, String showTime){
        try {
            nowShowingService.deleteNowShowing(movieId, location, showTime);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseWrapper<>("Now Showing movie Deleted."));
        }
        catch (MovieDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }
        catch (NowShowingDoesNotExistException e){
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(new ResponseWrapper<>(e.getMessage()));
        }

    }
}