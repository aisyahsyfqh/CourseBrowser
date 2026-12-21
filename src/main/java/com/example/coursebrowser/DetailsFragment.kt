package com.example.coursebrowser

import androidx.fragment.app.Fragment

class DetailFragment : Fragment() {

    // TODO 1: declare _binding (FragmentDetailBinding?) and the binding getter
    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    // TODO 2: get CourseViewModel with by activityViewModels()
    private val viewModel: CourseViewModel by activityViewModels()
}


