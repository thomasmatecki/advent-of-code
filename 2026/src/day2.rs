use std::{collections::HashMap, sync::LazyLock};

use aoc_lib::load_input;

static STEPS: LazyLock<HashMap<u8, u16>> = LazyLock::new(|| {
    let mut m = HashMap::<u8, u16>::new();
    m.insert(b'r', 0);
    m.insert(b'o', 1);
    m.insert(b'y', 2);
    m.insert(b'g', 3);
    m.insert(b'b', 4);
    m.insert(b'v', 5);
    m
});

static PROGRAM: LazyLock<Vec<i32>> = LazyLock::new(|| {
    load_input(&"input/2.txt")
        .iter()
        .map(|l| l.as_bytes())
        .map(|l| l.iter().map(|&c| STEPS[&c] as i32).collect())
        .next()
        .unwrap()
});

pub fn part1() -> String {
    let mut p: i32 = 0;
    let mut s: i32 = 0;

    for step in PROGRAM.iter() {
        let i = if *step == p {
            6
        } else {
            (*step - p).rem_euclid(6)
        };
        s += i;
        p = *step;
    }

    return s.to_string();
}

pub fn part2() -> String {
    let mut counts = [0; 6];
    let mut l = 5;

    // Put everything in runs of the same letter and count them
    for step in PROGRAM.iter() {
        counts[*step as usize] += 1;
    }
    // Start on an r. Include step from the starting r.
    let mut s = counts[0] * 6;
    // Add steps for each run to the same letter, except the first one.
    for i in 1..6 {
        if counts[i] > 0 {
            s += (counts[i] - 1) * 6;
            // Add steps to reach the next run.
            s += l;
            l = 5;
        } else {
            // Unless there was no run, in which case subtract a step from the
            // distance to the next run.
            l -= 1;
        }
    }

    return s.to_string();
}
